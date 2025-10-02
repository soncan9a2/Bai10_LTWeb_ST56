package vn.iotstar.Controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.Model.UserProfileModel;

@Controller
@RequestMapping("/user")
public class UserProfileController {
    
    @GetMapping("/profile")
    public String showProfile(Model model, HttpSession session) {
        // Simulate getting user data from session/database
        UserProfileModel profile = new UserProfileModel();
        profile.setUserId(1L);
        profile.setFullName("Huỳnh Thanh Nhân");
        profile.setEmail("nhan@example.com");
        profile.setPhoneNumber("0123456789");
        profile.setAddress("123 Đường ABC, Quận 1, TP.HCM");
        profile.setBio("Sinh viên ngành Công nghệ thông tin");
        profile.setCurrentAvatar("avatar.jpg");
        
        model.addAttribute("userProfile", profile);
        return "user/profile";
    }
    
    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("userProfile") UserProfileModel userProfile,
                               BindingResult result, Model model, HttpSession session) {
        
        if (result.hasErrors()) {
            model.addAttribute("userProfile", userProfile);
            return "user/profile";
        }
        
        // Simulate updating user profile
        // Trong thực tế, bạn sẽ cập nhật thông tin user trong database
        
        model.addAttribute("success", "Cập nhật thông tin thành công!");
        return "user/profile";
    }
}
