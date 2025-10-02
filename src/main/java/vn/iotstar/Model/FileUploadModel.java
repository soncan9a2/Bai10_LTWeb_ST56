package vn.iotstar.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.Validator.ValidFileSize;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileUploadModel {
    
    @NotNull(message = "File không được để trống")
    @ValidFileSize(maxSize = 10 * 1024 * 1024, message = "File phải có kích thước tối đa 10MB")
    private MultipartFile file;
    
    @NotBlank(message = "Mô tả file không được để trống")
    @Size(min = 5, max = 200, message = "Mô tả file phải có từ 5 đến 200 ký tự")
    private String description;
    
    @Pattern(regexp = "^(image|document|video|audio|other)$", message = "Loại file không hợp lệ")
    private String fileType = "other";
    
    @AssertTrue(message = "File phải có định dạng được hỗ trợ")
    public boolean isValidFileFormat() {
        if (file == null || file.isEmpty()) {
            return false;
        }
        
        String contentType = file.getContentType();
        if (contentType == null) {
            return false;
        }
        
        switch (fileType) {
            case "image":
                return contentType.startsWith("image/");
            case "document":
                return contentType.equals("application/pdf") ||
                       contentType.equals("application/msword") ||
                       contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document") ||
                       contentType.equals("application/vnd.ms-excel") ||
                       contentType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            case "video":
                return contentType.startsWith("video/");
            case "audio":
                return contentType.startsWith("audio/");
            case "other":
                return true;
            default:
                return false;
        }
    }
    
    @AssertTrue(message = "Kích thước file không được vượt quá giới hạn")
    public boolean isValidFileSize() {
        if (file == null || file.isEmpty()) {
            return false;
        }
        
        long maxSize;
        switch (fileType) {
            case "image":
                maxSize = 5 * 1024 * 1024;
                break;
            case "document":
                maxSize = 10 * 1024 * 1024;
                break;
            case "video":
                maxSize = 100 * 1024 * 1024;
                break;
            case "audio":
                maxSize = 20 * 1024 * 1024;
                break;
            case "other":
                maxSize = 5 * 1024 * 1024;
                break;
            default:
                maxSize = 5 * 1024 * 1024;
        }
        
        return file.getSize() <= maxSize;
    }
    
    @AssertTrue(message = "Tên file không được chứa ký tự đặc biệt")
    public boolean isValidFileName() {
        if (file == null || file.isEmpty()) {
            return false;
        }
        
        String fileName = file.getOriginalFilename();
        if (fileName == null) {
            return false;
        }
        
        return !fileName.contains("..") && 
               !fileName.contains("/") && 
               !fileName.contains("\\") &&
               !fileName.contains("<") &&
               !fileName.contains(">") &&
               !fileName.contains(":") &&
               !fileName.contains("\"") &&
               !fileName.contains("|") &&
               !fileName.contains("?") &&
               !fileName.contains("*");
    }
}
