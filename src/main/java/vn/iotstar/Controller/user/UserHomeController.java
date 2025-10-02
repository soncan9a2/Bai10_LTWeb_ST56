package vn.iotstar.Controller.user;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserHomeController {
    
    @GetMapping("/home")
    public String userHome(Model model) {
        model.addAttribute("pageTitle", "Trang người dùng");
        return "user/home";
    }
    
    @GetMapping("/dashboard")
    public String userDashboard(Model model) {
        model.addAttribute("pageTitle", "Dashboard");
        return "user/dashboard";
    }
    
    @GetMapping("/account")
    public String userAccount(Model model) {
        model.addAttribute("pageTitle", "Tài khoản");
        return "user/account";
    }
}
