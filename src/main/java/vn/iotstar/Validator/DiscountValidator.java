package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DiscountValidator implements ConstraintValidator<ValidDiscount, Double> {
    
    private double min;
    private double max;
    
    @Override
    public void initialize(ValidDiscount constraintAnnotation) {
        this.min = constraintAnnotation.min();
        this.max = constraintAnnotation.max();
    }
    
    @Override
    public boolean isValid(Double discount, ConstraintValidatorContext context) {
        if (discount == null) {
            return true;
        }
        
        if (discount < 0) {
            return false;
        }
        
        if (discount < min || discount > max) {
            return false;
        }
        
        if (discount != null) {
            String discountStr = discount.toString();
            if (discountStr.contains(".")) {
                String decimalPart = discountStr.substring(discountStr.indexOf(".") + 1);
                if (decimalPart.length() > 2) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
