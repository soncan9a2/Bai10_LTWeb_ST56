package vn.iotstar.Validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

public class FileSizeValidator implements ConstraintValidator<ValidFileSize, MultipartFile> {
    
    private long maxSize;
    private String[] allowedTypes;
    
    @Override
    public void initialize(ValidFileSize constraintAnnotation) {
        this.maxSize = constraintAnnotation.maxSize();
        this.allowedTypes = constraintAnnotation.allowedTypes();
    }
    
    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
        if (file == null || file.isEmpty()) {
            return true;
        }
        
        if (file.getSize() > maxSize) {
            return false;
        }
        
        if (allowedTypes.length > 0) {
            String contentType = file.getContentType();
            if (contentType == null) {
                return false;
            }
            
            boolean isAllowed = false;
            for (String allowedType : allowedTypes) {
                if (contentType.startsWith(allowedType)) {
                    isAllowed = true;
                    break;
                }
            }
            
            if (!isAllowed) {
                return false;
            }
        }
        
        return true;
    }
}
