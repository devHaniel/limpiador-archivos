package org.yourcompany.yourproject;

import org.yourcompany.yourproject.validaciones.IValidator;

public class ColumnConfig {
    
    private String name;
    private int columnIndex;
    private ColumnType type;
    private IValidator validator;

    private boolean required;
    private boolean unique;

    private Integer minLength;
    private Integer maxLength;

    private Integer min;
    private Integer max;

    private Double minDecimal;
    private Double maxDecimal;

    private String regex;

    private String dateFormat;

    private boolean trim;
    private boolean capitalize;

    

    public ColumnConfig(String name, int columnIndex, ColumnType type, IValidator validator, boolean required,
            boolean unique, Integer minLength, Integer maxLength, Integer min, Integer max, Double minDecimal,
            Double maxDecimal, String regex, String dateFormat, boolean trim, boolean capitalize) {
        this.name = name;
        this.columnIndex = columnIndex;
        this.type = type;
        this.validator = validator;
        this.required = required;
        this.unique = unique;
        this.minLength = minLength;
        this.maxLength = maxLength;
        this.min = min;
        this.max = max;
        this.minDecimal = minDecimal;
        this.maxDecimal = maxDecimal;
        this.regex = regex;
        this.dateFormat = dateFormat;
        this.trim = trim;
        this.capitalize = capitalize;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getColumnIndex() {
        return columnIndex;
    }
    public void setColumnIndex(int columnIndex) {
        this.columnIndex = columnIndex;
    }
    public ColumnConfig() {
    }

    public ColumnConfig(int columnIndex, ColumnType type, IValidator validator, boolean required, Integer min, Integer max) {
        this.columnIndex = columnIndex;
        this.type = type;
        this.validator = validator;
        this.required = required;
        this.min = min;
        this.max = max;
    }

    public ColumnType getType() {
        return type;
    }
    public void setType(ColumnType type) {
        this.type = type;
    }
    public boolean isRequired() {
        return required;
    }
    public void setRequired(boolean required) {
        this.required = required;
    }
    public boolean isUnique() {
        return unique;
    }
    public void setUnique(boolean unique) {
        this.unique = unique;
    }
    public Integer getMinLength() {
        return minLength;
    }
    public void setMinLength(Integer minLength) {
        this.minLength = minLength;
    }
    public Integer getMaxLength() {
        return maxLength;
    }
    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
    }
    public Integer getMin() {
        return min;
    }
    public void setMin(Integer min) {
        this.min = min;
    }
    public Integer getMax() {
        return max;
    }
    public void setMax(Integer max) {
        this.max = max;
    }
    public Double getMinDecimal() {
        return minDecimal;
    }
    public void setMinDecimal(Double minDecimal) {
        this.minDecimal = minDecimal;
    }
    public Double getMaxDecimal() {
        return maxDecimal;
    }
    public void setMaxDecimal(Double maxDecimal) {
        this.maxDecimal = maxDecimal;
    }
    public String getRegex() {
        return regex;
    }
    public void setRegex(String regex) {
        this.regex = regex;
    }
    public String getDateFormat() {
        return dateFormat;
    }
    public void setDateFormat(String dateFormat) {
        this.dateFormat = dateFormat;
    }
    public boolean isTrim() {
        return trim;
    }
    public void setTrim(boolean trim) {
        this.trim = trim;
    }
    public boolean isCapitalize() {
        return capitalize;
    }
    public void setCapitalize(boolean capitalize) {
        this.capitalize = capitalize;
    }

    public IValidator getValidator() {
        return validator;
    }
    public void setValidator(IValidator validator) {
        this.validator = validator;
    }
    
}
