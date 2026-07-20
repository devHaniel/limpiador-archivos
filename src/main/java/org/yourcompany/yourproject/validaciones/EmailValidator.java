package org.yourcompany.yourproject.validaciones;

import java.util.regex.Pattern;

import org.yourcompany.yourproject.ColumnConfig;
import org.yourcompany.yourproject.ValidationResult;

public class EmailValidator implements IValidator {
    private static final Pattern EMAIL =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    public ValidationResult validate(String value, ColumnConfig config) {

        ValidationResult result = new ValidationResult();

        if(value == null || value.isBlank()){

            if(config.isRequired())
                result.addError("Correo obligatorio");

            return result;
        }

        if(!EMAIL.matcher(value).matches()){
            result.addError("Correo inválido");
        }

        return result;
    }
}
