package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class QuantityValidator implements ConstraintValidator<ValidQuantity, Integer> {
    
    private int min;
    private int max;
    
    @Override
    public void initialize(ValidQuantity constraintAnnotation) {
        this.min = constraintAnnotation.min();
        this.max = constraintAnnotation.max();
    }
    
    @Override
    public boolean isValid(Integer quantity, ConstraintValidatorContext context) {
        if (quantity == null) {
            return true;
        }
        
        if (quantity < 0) {
            return false;
        }
        
        if (quantity < min || quantity > max) {
            return false;
        }
        
        return true;
    }
}
