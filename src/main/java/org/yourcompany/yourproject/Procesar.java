package org.yourcompany.yourproject;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.yourcompany.yourproject.validaciones.IValidator;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;

public class Procesar {


    String ruta;

    String[] encabezado;
    private List<String[]> filas = new ArrayList<>();

    private List<String[]> filasFallas = new ArrayList<>();

    private List<ColumnConfig> columnConfigs;


    public Procesar(String ruta, List<ColumnConfig> columnConfigs) {
        this.ruta = ruta;
        this.columnConfigs = columnConfigs;
    }

    public void procesar() {

        if(!Files.exists(Path.of(ruta)))
        {
            throw new RuntimeException("El archivo no existe en la ruta especificada: " + ruta);
        }

        lectura();

    }

    private boolean filaValida(String[] fila)
    {
        boolean valida = true;

        for (ColumnConfig config : columnConfigs) {
            int idx = config.getColumnIndex();
            if (idx < 0 || idx >= fila.length) continue;

            String valor = fila[idx];
            IValidator validator = config.getValidator();

            if (validator == null) continue;

            ValidationResult result = validator.validate(valor, config);

            if (!result.isValid()) {
                valida = false;
                System.err.printf("Columna %d: %s%n", idx, String.join("; ", result.getErrors()));
            }
        }

        return valida;
    }


    public void lectura()
    {
        try (CSVReader reader = new CSVReader(new FileReader(ruta))) {
            
            encabezado = reader.readNext(); // Leer la primera línea (encabezado)
            if (encabezado == null) {
                throw new RuntimeException("El archivo CSV está vacío o no tiene encabezado.");
            }
            
            String[] fila;

            while ((fila = reader.readNext()) != null) {
                if (filaValida(fila)) {
                    filas.add(fila);
                } else {
                    filasFallas.add(fila);
                }
            }
        } catch (IOException | CsvValidationException e) {
            e.printStackTrace();
        }
    }

    public void escribir()
    {
        Path archivoOriginal = Paths.get(ruta);

        String nombreArchivo = archivoOriginal
                .getFileName()
                .toString()
                .replace(".csv", "");

        Path archivoSalida = archivoOriginal
            .getParent()
            .resolve(nombreArchivo + "_procesado.csv");        

        try (CSVWriter writer = new CSVWriter(new FileWriter(archivoSalida.toFile()),
                CSVWriter.DEFAULT_SEPARATOR,
                CSVWriter.NO_QUOTE_CHARACTER,
                CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                CSVWriter.DEFAULT_LINE_END)) {

            writer.writeNext(encabezado);
            writer.writeAll(filas);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
