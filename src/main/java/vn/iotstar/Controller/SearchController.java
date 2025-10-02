package vn.iotstar.Controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.Model.SearchFilterModel;

@Controller
public class SearchController {
    
    @GetMapping("/search")
    public String showSearchForm(Model model) {
        model.addAttribute("searchFilter", new SearchFilterModel());
        return "search";
    }
    
    @PostMapping("/search")
    public String processSearch(@Valid @ModelAttribute("searchFilter") SearchFilterModel searchFilter,
                               BindingResult result, Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("searchFilter", searchFilter);
            return "search";
        }
        
        // Simulate search logic
        // Trong thực tế, bạn sẽ thực hiện tìm kiếm trong database
        
        model.addAttribute("results", "Kết quả tìm kiếm...");
        model.addAttribute("searchFilter", searchFilter);
        return "search";
    }
    
    @GetMapping("/advanced-search")
    public String showAdvancedSearchForm(Model model) {
        model.addAttribute("searchFilter", new SearchFilterModel());
        return "advanced-search";
    }
    
    @PostMapping("/advanced-search")
    public String processAdvancedSearch(@Valid @ModelAttribute("searchFilter") SearchFilterModel searchFilter,
                                       BindingResult result, Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("searchFilter", searchFilter);
            return "advanced-search";
        }
        
        // Simulate advanced search logic
        model.addAttribute("results", "Kết quả tìm kiếm nâng cao...");
        model.addAttribute("searchFilter", searchFilter);
        return "advanced-search";
    }
}
