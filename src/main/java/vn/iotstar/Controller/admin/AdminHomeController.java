package vn.iotstar.Controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminHomeController {
    
    @GetMapping("/home")
    public String adminHome(Model model) {
        model.addAttribute("pageTitle", "Trang quản trị");
        return "admin/home";
    }
}
