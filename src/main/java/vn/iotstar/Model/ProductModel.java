package vn.iotstar.Model;

import java.util.Date;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.AssertTrue;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.Validator.ValidPrice;
import vn.iotstar.Validator.ValidQuantity;
import vn.iotstar.Validator.ValidDiscount;
import vn.iotstar.Validator.ValidFileSize;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductModel {
    private Long productId;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 2, max = 500, message = "Tên sản phẩm phải có từ 2 đến 500 ký tự")
    @Pattern(regexp = "^[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂÂÊÔƠưăâêôơ0-9\\s\\-&().,!?]+$", 
             message = "Tên sản phẩm chứa ký tự không hợp lệ")
    private String productName;

    @ValidQuantity(min = 0, max = 10000, message = "Số lượng phải từ 0 đến 10,000")
    private Integer quantity;

    @ValidPrice(min = 0.0, max = 1000000000.0, message = "Giá sản phẩm phải từ 0 đến 1 tỷ VNĐ")
    private Double unitPrice;

    private String images;
    
    @ValidFileSize(maxSize = 5 * 1024 * 1024, allowedTypes = {"image/"}, 
                   message = "File ảnh phải có kích thước tối đa 5MB và định dạng JPG, PNG, GIF")
    private MultipartFile imageFile;

    @NotBlank(message = "Mô tả sản phẩm không được để trống")
    @Size(min = 10, max = 2000, message = "Mô tả sản phẩm phải có từ 10 đến 2000 ký tự")
    private String description;

    @ValidDiscount(min = 0.0, max = 100.0, message = "Giảm giá phải từ 0% đến 100%")
    private Double discount;

    private Date createDate;

    @NotNull(message = "Trạng thái sản phẩm không được để trống")
    @Min(value = 0, message = "Trạng thái phải là 0 hoặc 1")
    @Max(value = 1, message = "Trạng thái phải là 0 hoặc 1")
    private Short status;

    @NotNull(message = "Danh mục sản phẩm không được để trống")
    private Long cateId;
    
    @Size(max = 100, message = "SKU không được vượt quá 100 ký tự")
    @Pattern(regexp = "^[A-Z0-9\\-]+$", message = "SKU chỉ được chứa chữ hoa, số và dấu gạch ngang")
    private String sku;
    
    @Size(max = 200, message = "Từ khóa SEO không được vượt quá 200 ký tự")
    private String seoKeywords;
    
    @Size(max = 500, message = "Mô tả SEO không được vượt quá 500 ký tự")
    private String seoDescription;
    
    @DecimalMin(value = "0.0", message = "Trọng lượng phải lớn hơn hoặc bằng 0")
    @DecimalMax(value = "1000.0", message = "Trọng lượng không được vượt quá 1000kg")
    private Double weight;
    
    @Size(max = 50, message = "Đơn vị không được vượt quá 50 ký tự")
    private String unit;
    
    @Min(value = 0, message = "Lượt xem phải lớn hơn hoặc bằng 0")
    private Integer viewCount = 0;
    
    @Min(value = 0, message = "Lượt mua phải lớn hơn hoặc bằng 0")
    private Integer purchaseCount = 0;

    private Boolean isEdit = false;
    
    @AssertTrue(message = "Tên sản phẩm không được chứa từ cấm")
    public boolean isValidProductName() {
        if (productName == null) return true;
        
        String[] forbiddenWords = {"fake", "giả", "nhái", "copy", "spam"};
        String lowerName = productName.toLowerCase();
        
        for (String word : forbiddenWords) {
            if (lowerName.contains(word)) {
                return false;
            }
        }
        return true;
    }
    
    @AssertTrue(message = "Giá sau giảm phải lớn hơn 0")
    public boolean isValidFinalPrice() {
        if (unitPrice == null || discount == null) return true;
        
        double finalPrice = unitPrice * (1 - discount / 100.0);
        return finalPrice > 0;
    }
}


