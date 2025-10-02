package vn.iotstar.Controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.Model.FileUploadModel;

@Controller
@RequestMapping("/user")
public class FileUploadController {
    
    @GetMapping("/upload")
    public String showUploadForm(Model model) {
        model.addAttribute("fileUpload", new FileUploadModel());
        return "user/upload";
    }
    
    @PostMapping("/upload")
    public String processUpload(@Valid @ModelAttribute("fileUpload") FileUploadModel fileUpload,
                               BindingResult result, Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("fileUpload", fileUpload);
            return "user/upload";
        }
        
        // Simulate file upload logic
        // Trong thực tế, bạn sẽ lưu file vào server và thông tin vào database
        
        model.addAttribute("success", "Upload file thành công!");
        return "user/upload";
    }
}
