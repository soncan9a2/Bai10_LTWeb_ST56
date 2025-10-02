package vn.iotstar.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import vn.iotstar.Validator.ValidPassword;
import vn.iotstar.Validator.ValidUsername;
import vn.iotstar.Validator.ValidVietnameseName;
import vn.iotstar.Validator.ValidVietnamesePhone;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegistrationModel {
    
    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ tên phải có từ 2 đến 100 ký tự")
    @ValidVietnameseName
    private String fullName;
    
    @NotBlank(message = "Tên đăng nhập không được để trống")
    @Size(min = 3, max = 50, message = "Tên đăng nhập phải có từ 3 đến 50 ký tự")
    @ValidUsername
    private String username;
    
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    @Size(max = 100, message = "Email không được vượt quá 100 ký tự")
    private String email;
    
    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 8, max = 100, message = "Mật khẩu phải có từ 8 đến 100 ký tự")
    @ValidPassword
    private String password;
    
    @NotBlank(message = "Xác nhận mật khẩu không được để trống")
    private String confirmPassword; 
    
    @ValidVietnamesePhone
    private String phoneNumber;
    
    @NotNull(message = "Ngày sinh không được để trống")
    @Past(message = "Ngày sinh phải là ngày trong quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOfBirth;
    
    @NotBlank(message = "Địa chỉ không được để trống")
    @Size(min = 10, max = 200, message = "Địa chỉ phải có từ 10 đến 200 ký tự")
    private String address;
    
    @AssertTrue(message = "Mật khẩu và xác nhận mật khẩu phải giống nhau")
    public boolean isPasswordMatching() {
        return password != null && password.equals(confirmPassword);
    }
    
    @AssertTrue(message = "Bạn phải đồng ý với điều khoản sử dụng")
    private Boolean agreeToTerms = false;
}
