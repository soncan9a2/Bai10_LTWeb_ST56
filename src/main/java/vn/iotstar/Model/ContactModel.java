package vn.iotstar.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import vn.iotstar.Validator.ValidVietnameseName;
import vn.iotstar.Validator.ValidVietnamesePhone;
import vn.iotstar.Validator.ValidEmail;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactModel {
    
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
    
    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 200, message = "Tiêu đề phải có từ 5 đến 200 ký tự")
    private String subject;
    
    @NotBlank(message = "Loại liên hệ không được để trống")
    @Pattern(regexp = "^(Hỗ trợ kỹ thuật|Khiếu nại|Góp ý|Đề xuất tính năng|Khác)$", 
             message = "Loại liên hệ không hợp lệ")
    private String contactType;
    
    @NotBlank(message = "Nội dung không được để trống")
    @Size(min = 10, max = 2000, message = "Nội dung phải có từ 10 đến 2000 ký tự")
    private String message;
    
    @NotNull(message = "Mức độ ưu tiên không được để trống")
    @Min(value = 1, message = "Mức độ ưu tiên phải từ 1 đến 5")
    @Max(value = 5, message = "Mức độ ưu tiên phải từ 1 đến 5")
    private Integer priority;
    
    @AssertTrue(message = "Bạn phải đồng ý với chính sách bảo mật")
    private Boolean agreeToPrivacy = false;
    
    @AssertTrue(message = "Bạn phải xác nhận không phải là robot")
    private Boolean notRobot = false;
}
