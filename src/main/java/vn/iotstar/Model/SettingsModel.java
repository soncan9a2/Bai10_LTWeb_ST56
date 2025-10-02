package vn.iotstar.Model;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SettingsModel {
    
    private Long userId;
    
    // Notification Settings
    @NotNull(message = "Cài đặt thông báo email không được để trống")
    private Boolean emailNotifications = true;
    
    @NotNull(message = "Cài đặt thông báo SMS không được để trống")
    private Boolean smsNotifications = false;
    
    @NotNull(message = "Cài đặt thông báo push không được để trống")
    private Boolean pushNotifications = true;
    
    // Privacy Settings
    @NotNull(message = "Cài đặt hiển thị profile không được để trống")
    private Boolean showProfile = true;
    
    @NotNull(message = "Cài đặt hiển thị email không được để trống")
    private Boolean showEmail = false;
    
    @NotNull(message = "Cài đặt hiển thị số điện thoại không được để trống")
    private Boolean showPhone = false;
    
    // Language & Region
    @NotBlank(message = "Ngôn ngữ không được để trống")
    @Pattern(regexp = "^(vi|en|ja|ko|zh)$", message = "Ngôn ngữ không được hỗ trợ")
    private String language = "vi";
    
    @NotBlank(message = "Múi giờ không được để trống")
    @Pattern(regexp = "^[A-Za-z/]+$", message = "Múi giờ không hợp lệ")
    private String timezone = "Asia/Ho_Chi_Minh";
    
    @NotBlank(message = "Định dạng ngày không được để trống")
    @Pattern(regexp = "^(dd/MM/yyyy|MM/dd/yyyy|yyyy-MM-dd)$", message = "Định dạng ngày không hợp lệ")
    private String dateFormat = "dd/MM/yyyy";
    
    // Security Settings
    @NotNull(message = "Cài đặt xác thực 2FA không được để trống")
    private Boolean twoFactorAuth = false;
    
    @NotNull(message = "Cài đặt đăng nhập từ thiết bị mới không được để trống")
    private Boolean loginFromNewDevice = true;
    
    @Min(value = 5, message = "Thời gian timeout phải ít nhất 5 phút")
    @Max(value = 60, message = "Thời gian timeout không được vượt quá 60 phút")
    private Integer sessionTimeout = 30;
    
    // Display Settings
    @NotNull(message = "Chế độ tối không được để trống")
    private Boolean darkMode = false;
    
    @NotBlank(message = "Chủ đề không được để trống")
    @Pattern(regexp = "^(default|blue|green|purple|orange)$", message = "Chủ đề không hợp lệ")
    private String theme = "default";
    
    @Min(value = 10, message = "Kích thước font phải ít nhất 10px")
    @Max(value = 24, message = "Kích thước font không được vượt quá 24px")
    private Integer fontSize = 14;
    
    // Data Settings
    @NotNull(message = "Cài đặt lưu trữ dữ liệu không được để trống")
    private Boolean dataRetention = true;
    
    @Min(value = 30, message = "Thời gian lưu trữ phải ít nhất 30 ngày")
    @Max(value = 365, message = "Thời gian lưu trữ không được vượt quá 365 ngày")
    private Integer retentionDays = 90;
    
    @AssertTrue(message = "Ít nhất một loại thông báo phải được bật")
    public boolean isAtLeastOneNotificationEnabled() {
        return emailNotifications || smsNotifications || pushNotifications;
    }
}
