package vn.iotstar.Controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.Model.ContactModel;

@Controller
public class ContactController {
    
    @GetMapping("/contact")
    public String showContactForm(Model model) {
        model.addAttribute("contact", new ContactModel());
        return "contact";
    }
    
    @PostMapping("/contact")
    public String processContact(@Valid @ModelAttribute("contact") ContactModel contact,
                                BindingResult result, Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("contact", contact);
            return "contact";
        }
        
        // Simulate sending contact message
        // Trong thực tế, bạn sẽ lưu tin nhắn vào database hoặc gửi email
        
        model.addAttribute("success", "Gửi tin nhắn thành công! Chúng tôi sẽ phản hồi sớm nhất có thể.");
        return "contact";
    }
}
