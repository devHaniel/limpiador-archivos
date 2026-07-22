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
    private List<FilaError> filasFallas = new ArrayList<>();
    private List<ColumnConfig> columnConfigs;
    private boolean leido = false;

    public static class FilaError {
        private final String[] fila;
        private final List<String> errores;

        FilaError(String[] fila, List<String> errores) {
            this.fila = fila;
            this.errores = errores;
        }

        public String[] getFila() { return fila; }
        public List<String> getErrores() { return errores; }
    }

    public Procesar(String ruta, List<ColumnConfig> columnConfigs) {
        this.ruta = ruta;
        this.columnConfigs = columnConfigs;
    }

    public void procesar() {
        if (!Files.exists(Path.of(ruta))) {
            throw new RuntimeException("El archivo no existe en la ruta especificada: " + ruta);
        }
        lectura();
    }

    private ValidationResult filaValida(String[] fila) {
        ValidationResult result = new ValidationResult();

        for (ColumnConfig config : columnConfigs) {
            int idx = config.getColumnIndex();
            if (idx < 0 || idx >= fila.length) continue;

            String valor = fila[idx];
            IValidator validator = config.getValidator();
            if (validator == null) continue;

            ValidationResult r = validator.validate(valor, config);
            if (!r.isValid()) {
                result.addErrors(r.getErrors());
            }
        }

        return result;
    }


    public void lectura() {
        if (leido) return;
        leido = true;

        try (CSVReader reader = new CSVReader(new FileReader(ruta))) {
            encabezado = reader.readNext();
            if (encabezado == null) {
                throw new RuntimeException("El archivo CSV está vacío o no tiene encabezado.");
            }

            String[] fila;
            while ((fila = reader.readNext()) != null) {
                ValidationResult result = filaValida(fila);
                if (result.isValid()) {
                    filas.add(fila);
                } else {
                    filasFallas.add(new FilaError(fila, result.getErrors()));
                }
            }
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException("Error al leer el archivo CSV", e);
        }
    }

    public String previsualizacion() {
        if (!leido) {
            if (!Files.exists(Path.of(ruta))) {
                throw new RuntimeException("El archivo no existe en la ruta especificada: " + ruta);
            }
            lectura();
        }

        if (encabezado == null || encabezado.length == 0) {
            throw new RuntimeException("Error en lectura, no existen datos a mostrar.");
        }

        StringBuilder sB = new StringBuilder();

        sB.append("=== VISTA PREVIA ===\n");
        sB.append("Encabezado: ").append(String.join(" | ", encabezado)).append("\n");
        sB.append("Primeras 5 filas:\n");

        int limite = Math.min(filas.size(), 5);
        for (int i = 0; i < limite; i++) {
            sB.append("  ").append(String.join(" | ", filas.get(i))).append("\n");
        }

        if (filas.size() > 5) {
            sB.append("  ... y ").append(filas.size() - 5).append(" filas más.\n");
        }

        return sB.toString();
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
            throw new RuntimeException("Error al escribir el archivo de salida", e);
        }
    }

    public List<FilaError> getFilasFallas() {
        return filasFallas;
    }


}
