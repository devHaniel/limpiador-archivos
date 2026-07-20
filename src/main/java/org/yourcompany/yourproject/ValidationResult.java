package org.yourcompany.yourproject;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {
     private boolean valid;
    private List<String> errors = new ArrayList<>();

    public void addError(String error){
        valid = false;
        errors.add(error);
    }

    public boolean isValid(){
        return errors.isEmpty();
    }

    public List<String> getErrors(){
        return errors;
    }
}
