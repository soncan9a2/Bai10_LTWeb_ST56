package vn.iotstar.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.Validator.ValidVietnameseName;
import vn.iotstar.Validator.ValidVietnamesePhone;
import vn.iotstar.Validator.ValidEmail;
import vn.iotstar.Validator.ValidFileSize;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileModel {
    
    private Long userId;
    
    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ tên phải có từ 2 đến 100 ký tự")
    @ValidVietnameseName
    private String fullName;
    
    @NotBlank(message = "Email không được để trống")
    @Size(max = 100, message = "Email không được vượt quá 100 ký tự")
    @ValidEmail
    private String email;
    
    @ValidVietnamesePhone
    private String phoneNumber;
    
    @NotNull(message = "Ngày sinh không được để trống")
    @Past(message = "Ngày sinh phải là ngày trong quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOfBirth;
    
    @NotBlank(message = "Địa chỉ không được để trống")
    @Size(min = 10, max = 200, message = "Địa chỉ phải có từ 10 đến 200 ký tự")
    private String address;
    
    @Size(max = 500, message = "Mô tả không được vượt quá 500 ký tự")
    private String bio;
    
    @Pattern(regexp = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$", 
             message = "Website không hợp lệ")
    private String website;
    
    @Pattern(regexp = "^@[a-zA-Z0-9_]{1,15}$", message = "Twitter handle không hợp lệ (bắt đầu bằng @)")
    private String twitterHandle;
    
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", 
             message = "Email liên hệ không hợp lệ")
    private String contactEmail;
    
    private String currentAvatar; 
    
    @ValidFileSize(maxSize = 5 * 1024 * 1024, allowedTypes = {"image/jpeg", "image/png", "image/gif"}, 
                   message = "File ảnh đại diện phải có kích thước tối đa 5MB và định dạng JPG, PNG, GIF")
    private MultipartFile avatarFile;
}
