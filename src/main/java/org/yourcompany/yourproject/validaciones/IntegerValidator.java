package org.yourcompany.yourproject.validaciones;

import org.yourcompany.yourproject.ColumnConfig;
import org.yourcompany.yourproject.Validaciones;
import org.yourcompany.yourproject.ValidationResult;

public class IntegerValidator implements  IValidator {

    @Override
    public ValidationResult validate(String value, ColumnConfig config) {
         ValidationResult result = new ValidationResult();

        if(value == null || value.isBlank()){

            if(config.isRequired())
                result.addError("Campo obligatorio");

            return result;
        }

        try{

            int number = Integer.parseInt(value);

            if(config.getMin() != null && number < config.getMin())
                result.addError("Valor menor al mínimo");

            if(config.getMax() != null && number > config.getMax())
                result.addError("Valor mayor al máximo");


        }catch(NumberFormatException e){

            result.addError("No es un entero válido");

        }

        return result;
    }

}
