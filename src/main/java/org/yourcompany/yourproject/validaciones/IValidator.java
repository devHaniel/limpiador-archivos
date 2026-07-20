package org.yourcompany.yourproject.validaciones;

import org.yourcompany.yourproject.ColumnConfig;
import org.yourcompany.yourproject.ValidationResult;

public interface IValidator {
    ValidationResult validate(String value, ColumnConfig config);
}
