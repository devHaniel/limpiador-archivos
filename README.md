# consolacsv

Herramienta en Java para leer, validar y procesar archivos CSV.

## Estado

Proyecto en fase inicial de desarrollo.

## Requisitos

- Java 21+
- Maven

## Dependencias

- [OpenCSV](https://opencsv.sourceforge.net/) 5.9

## Funcionalidad

- Lectura de archivos CSV con OpenCSV
- Validación de columnas mediante configuración (`ColumnConfig`)
- Separación de filas válidas e inválidas
- Exportación de filas válidas a un nuevo archivo `_procesado.csv`

### Tipos de columna soportados

`STRING`, `INTEGER`, `DECIMAL`, `DATE`, `EMAIL`, `PHONE`, `BOOLEAN`

### Validaciones por columna

- **required** — campo obligatorio
- **unique** — valor único
- **minLength / maxLength** — longitud de string
- **min / max** — rango de enteros
- **minDecimal / maxDecimal** — rango de decimales
- **regex** — expresión regular
- **dateFormat** — formato de fecha
- **trim / capitalize** — transformaciones de texto

### Validadores incluidos

- `StringValidator` — longitud, regex, obligatorio
- `IntegerValidator` — parseo entero, rango, obligatorio
- `EmailValidator` — formato de correo, obligatorio

Se puede extender implementando la interfaz `IValidator`.

## Cómo usar

Configurar las columnas en `Consolacsv.java`:

```java
List<ColumnConfig> configs = List.of(
    new ColumnConfig(0, ColumnType.INTEGER, new IntegerValidator(), true, 18, 99),
    new ColumnConfig(1, ColumnType.STRING, new StringValidator(), true, null, null),
    new ColumnConfig(2, ColumnType.EMAIL, new EmailValidator(), true, null, null)
);

Procesar p = new Procesar("ruta/del/archivo.csv", configs);
p.procesar();   // lee y valida
p.escribir();   // genera *_procesado.csv
```

## Compilar y ejecutar

```bash
mvn clean compile exec:java
```

## Ejemplo

`prueba.csv` incluido en el repositorio para pruebas.
