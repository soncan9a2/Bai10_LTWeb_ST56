package vn.iotstar.Controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.Model.LoginModel;

@Controller
public class AuthController {
    
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("loginModel", new LoginModel());
        return "login";
    }
    
    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginModel") LoginModel loginModel,
                              BindingResult result,
                              HttpSession session,
                              Model model) {
        
        if (result.hasErrors()) {
            return "login";
        }
        
        if (isValidUser(loginModel.getUsername(), loginModel.getPassword())) {
            String role = getUserRole(loginModel.getUsername());
            
            session.setAttribute("username", loginModel.getUsername());
            session.setAttribute("role", role);
            session.setAttribute("isLoggedIn", true);
            
            if (role.equals("ADMIN")) {
                return "redirect:/admin/home";
            } else if (role.equals("USER")) {
                return "redirect:/user/home";
            }
        }
        
        model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
        return "login";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    
    private boolean isValidUser(String username, String password) {
        return (username.equals("admin") && password.equals("admin123")) ||
               (username.equals("user") && password.equals("user123"));
    }
    
    private String getUserRole(String username) {
        if (username.equals("admin")) {
            return "ADMIN";
        } else if (username.equals("user")) {
            return "USER";
        }
        return "USER";
    }
}
