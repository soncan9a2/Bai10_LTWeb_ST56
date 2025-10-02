package vn.iotstar.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.AssertTrue;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.Validator.ValidFileSize;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryModel {
    private Long cateId;

    @NotBlank(message = "Tên danh mục không được để trống")
    @Size(min = 2, max = 200, message = "Tên danh mục phải có từ 2 đến 200 ký tự")
    @Pattern(regexp = "^[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂÂÊÔƠưăâêôơ0-9\\s\\-&()]+$", 
             message = "Tên danh mục chỉ được chứa chữ cái, số, khoảng trắng, dấu gạch ngang, dấu & và dấu ngoặc")
    private String cateName;

    private String icons;
    
    @ValidFileSize(maxSize = 2 * 1024 * 1024, allowedTypes = {"image/"}, 
                   message = "File ảnh phải có kích thước tối đa 2MB và định dạng JPG, PNG, GIF")
    private MultipartFile iconFile;

    @Min(value = 0, message = "Trạng thái phải là 0 hoặc 1")
    @Max(value = 1, message = "Trạng thái phải là 0 hoặc 1")
    private Integer status = 1;
    
    @Size(max = 500, message = "Mô tả danh mục không được vượt quá 500 ký tự")
    private String description;
    
    @Pattern(regexp = "^[a-z0-9\\-]+$", message = "Slug chỉ được chứa chữ thường, số và dấu gạch ngang")
    private String slug;
    
    @Min(value = 0, message = "Thứ tự sắp xếp phải lớn hơn hoặc bằng 0")
    @Max(value = 999, message = "Thứ tự sắp xếp không được vượt quá 999")
    private Integer sortOrder = 0;

    private Boolean isEdit = false;
    
    @AssertTrue(message = "Tên danh mục không được chứa từ cấm")
    public boolean isValidCategoryName() {
        if (cateName == null) return true;
        
        String[] forbiddenWords = {"admin", "root", "system", "test", "demo"};
        String lowerName = cateName.toLowerCase();
        
        for (String word : forbiddenWords) {
            if (lowerName.contains(word)) {
                return false;
            }
        }
        return true;
    }
}
