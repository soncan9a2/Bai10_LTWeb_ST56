package vn.iotstar.Controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.Model.SettingsModel;

@Controller
@RequestMapping("/user")
public class SettingsController {
    
    @GetMapping("/settings")
    public String showSettings(Model model, HttpSession session) {
        // Simulate getting user settings from session/database
        SettingsModel settings = new SettingsModel();
        settings.setUserId(1L);
        settings.setEmailNotifications(true);
        settings.setSmsNotifications(false);
        settings.setPushNotifications(true);
        settings.setShowProfile(true);
        settings.setShowEmail(false);
        settings.setShowPhone(false);
        settings.setLanguage("vi");
        settings.setTimezone("Asia/Ho_Chi_Minh");
        settings.setDateFormat("dd/MM/yyyy");
        settings.setTwoFactorAuth(false);
        settings.setLoginFromNewDevice(true);
        settings.setSessionTimeout(30);
        settings.setDarkMode(false);
        settings.setTheme("default");
        settings.setFontSize(14);
        settings.setDataRetention(true);
        settings.setRetentionDays(90);
        
        model.addAttribute("settings", settings);
        return "user/settings";
    }
    
    @PostMapping("/settings")
    public String updateSettings(@Valid @ModelAttribute("settings") SettingsModel settings,
                                BindingResult result, Model model, HttpSession session) {
        
        if (result.hasErrors()) {
            model.addAttribute("settings", settings);
            return "user/settings";
        }
        
        // Simulate updating user settings
        // Trong thực tế, bạn sẽ cập nhật cài đặt user trong database
        
        model.addAttribute("success", "Cập nhật cài đặt thành công!");
        return "user/settings";
    }
}
