package vn.iotstar.Controller.admin;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import vn.iotstar.Entity.ProductEntity;
import vn.iotstar.Model.ProductModel;
import vn.iotstar.Service.IProductService;
import vn.iotstar.Service.ICategoryService;
import vn.iotstar.Service.IFileUploadService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/products")
public class ProductController {

    @Autowired
    IProductService productService;
    
    @Autowired
    ICategoryService categoryService;
    
    @Autowired
    IFileUploadService fileUploadService;
    
    @Autowired
    MessageSource messageSource;

    @GetMapping("/list")
    public String list(ModelMap model) {
        List<ProductEntity> list = productService.findAll();
        model.addAttribute("products", list);
        return "admin/products/list";
    }
    
    @GetMapping("/add")
    public String add(ModelMap model) {
        ProductModel productModel = new ProductModel();
        productModel.setIsEdit(false);
        model.addAttribute("product", productModel);
        model.addAttribute("categories", categoryService.findAll());
        return "admin/products/addOrEdit";
    }
    
    @PostMapping("/saveOrUpdate")
    public ModelAndView saveOrUpdate(ModelMap model,
            @Valid @ModelAttribute("product") ProductModel productModel,
            BindingResult result) {
        
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return new ModelAndView("admin/products/addOrEdit");
        }
        
        ProductEntity entity = new ProductEntity();
        BeanUtils.copyProperties(productModel, entity);
        
        if (productModel.getCateId() != null) {
            entity.setCategory(categoryService.findById(productModel.getCateId()).orElse(null));
        }
        
        if (entity.getCreateDate() == null) {
            entity.setCreateDate(new java.util.Date());
        }
        
        productService.save(entity);
        String messageKey = productModel.getIsEdit() ? "iotstar.message.edit.success" : "iotstar.message.success";
        String message = messageSource.getMessage(messageKey, null, LocaleContextHolder.getLocale());
        model.addAttribute("message", message);
        return new ModelAndView("forward:/admin/products/list", model);
    }
}


