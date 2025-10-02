package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class EmailValidator implements ConstraintValidator<ValidEmail, String> {
    
    private static final String EMAIL_PATTERN = 
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
    
    private static final String[] BLOCKED_DOMAINS = {
        "tempmail.com", "10minutemail.com", "guerrillamail.com", 
        "mailinator.com", "throwaway.email", "temp-mail.org"
    };
    
    @Override
    public void initialize(ValidEmail constraintAnnotation) {
    }
    
    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email == null || email.trim().isEmpty()) {
            return true;
        }
        
        if (!pattern.matcher(email).matches()) {
            return false;
        }
        
        String domain = email.substring(email.lastIndexOf("@") + 1).toLowerCase();
        for (String blockedDomain : BLOCKED_DOMAINS) {
            if (domain.equals(blockedDomain)) {
                return false;
            }
        }
        
        if (email.length() > 254) {
            return false;
        }
        
        return true;
    }
}
