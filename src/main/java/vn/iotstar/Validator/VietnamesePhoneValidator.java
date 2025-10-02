package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class VietnamesePhoneValidator implements ConstraintValidator<ValidVietnamesePhone, String> {
    
    @Override
    public void initialize(ValidVietnamesePhone constraintAnnotation) {
    }
    
    @Override
    public boolean isValid(String phoneNumber, ConstraintValidatorContext context) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return true;
        }
        
        String cleanPhone = phoneNumber.replaceAll("[^0-9]", "");
        
        return cleanPhone.matches("^(03[2-9]|05[6-9]|07[0-9]|08[1-9]|09[0-9])[0-9]{7}$") ||
               cleanPhone.matches("^(02[0-9])[0-9]{8}$") ||
               cleanPhone.matches("^(03[0-1]|04[0-9]|05[0-5]|06[0-9]|08[0])[0-9]{7,8}$");
    }
}
