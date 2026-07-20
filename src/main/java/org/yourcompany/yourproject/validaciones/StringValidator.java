package org.yourcompany.yourproject.validaciones;

import org.yourcompany.yourproject.ColumnConfig;
import org.yourcompany.yourproject.ValidationResult;

public class StringValidator implements IValidator {

    @Override
    public ValidationResult validate(String value, ColumnConfig config) {

        ValidationResult result = new ValidationResult();

        if(value == null || value.isBlank()){

            if(config.isRequired())
                result.addError("Campo obligatorio");

            return result;
        }

        if(config.getMinLength() != null &&
                value.length() < config.getMinLength()){

            result.addError("Muy corto");
        }

        if(config.getMaxLength() != null &&
                value.length() > config.getMaxLength()){

            result.addError("Muy largo");
        }

        if(config.getRegex() != null){

            if(!value.matches(config.getRegex())){
                result.addError("No cumple el formato");
            }

        }

        return result;
    }

}