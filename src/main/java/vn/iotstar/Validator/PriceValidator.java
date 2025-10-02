package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator implements ConstraintValidator<ValidPrice, Double> {
    
    private double min;
    private double max;
    
    @Override
    public void initialize(ValidPrice constraintAnnotation) {
        this.min = constraintAnnotation.min();
        this.max = constraintAnnotation.max();
    }
    
    @Override
    public boolean isValid(Double price, ConstraintValidatorContext context) {
        if (price == null) {
            return true;
        }
        
        if (price < 0) {
            return false;
        }
        
        if (price < min || price > max) {
            return false;
        }
        
        if (price != null) {
            String priceStr = price.toString();
            if (priceStr.contains(".")) {
                String decimalPart = priceStr.substring(priceStr.indexOf(".") + 1);
                if (decimalPart.length() > 2) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
