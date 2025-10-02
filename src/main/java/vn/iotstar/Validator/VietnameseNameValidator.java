package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class VietnameseNameValidator implements ConstraintValidator<ValidVietnameseName, String> {
    
    @Override
    public void initialize(ValidVietnameseName constraintAnnotation) {
    }
    
    @Override
    public boolean isValid(String name, ConstraintValidatorContext context) {
        if (name == null || name.trim().isEmpty()) {
            return true;
        }
        
        
        return name.matches("^[^0-9!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]+$");
    }
}
