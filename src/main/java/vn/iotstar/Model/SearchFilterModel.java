package vn.iotstar.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchFilterModel {
    
    @Size(max = 100, message = "Từ khóa tìm kiếm không được vượt quá 100 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9ÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂÂÊÔƠưăâêôơ\\s]*$", 
             message = "Từ khóa chỉ được chứa chữ cái, số và khoảng trắng")
    private String keyword;
    
    @Min(value = 0, message = "Giá tối thiểu không được âm")
    @Max(value = 1000000000, message = "Giá tối thiểu không được vượt quá 1 tỷ")
    private Double minPrice;
    
    @Min(value = 0, message = "Giá tối đa không được âm")
    @Max(value = 1000000000, message = "Giá tối đa không được vượt quá 1 tỷ")
    private Double maxPrice;
    
    @Min(value = 0, message = "Số lượng tối thiểu không được âm")
    @Max(value = 10000, message = "Số lượng tối thiểu không được vượt quá 10,000")
    private Integer minQuantity;
    
    @Min(value = 0, message = "Số lượng tối đa không được âm")
    @Max(value = 10000, message = "Số lượng tối đa không được vượt quá 10,000")
    private Integer maxQuantity;
    
    @Min(value = 0, message = "Giảm giá tối thiểu không được âm")
    @Max(value = 100, message = "Giảm giá tối thiểu không được vượt quá 100%")
    private Double minDiscount;
    
    @Min(value = 0, message = "Giảm giá tối đa không được âm")
    @Max(value = 100, message = "Giảm giá tối đa không được vượt quá 100%")
    private Double maxDiscount;
    
    @Pattern(regexp = "^(active|inactive|all)$", message = "Trạng thái không hợp lệ")
    private String status = "all";
    
    @Pattern(regexp = "^(name|price|quantity|discount|date)$", message = "Trường sắp xếp không hợp lệ")
    private String sortBy = "name";
    
    @Pattern(regexp = "^(asc|desc)$", message = "Thứ tự sắp xếp không hợp lệ")
    private String sortOrder = "asc";
    
    @Min(value = 1, message = "Trang phải ít nhất là 1")
    @Max(value = 1000, message = "Trang không được vượt quá 1000")
    private Integer page = 1;
    
    @Min(value = 5, message = "Số item mỗi trang phải ít nhất là 5")
    @Max(value = 100, message = "Số item mỗi trang không được vượt quá 100")
    private Integer size = 10;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "Ngày bắt đầu không được là ngày tương lai")
    private Date startDate;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "Ngày kết thúc không được là ngày tương lai")
    private Date endDate;
    
    @Size(max = 50, message = "Danh mục không được vượt quá 50 ký tự")
    private String category;
    
    @Pattern(regexp = "^(all|today|week|month|year)$", message = "Khoảng thời gian không hợp lệ")
    private String timeRange = "all";
    
    @AssertTrue(message = "Giá tối thiểu phải nhỏ hơn hoặc bằng giá tối đa")
    public boolean isValidPriceRange() {
        if (minPrice == null || maxPrice == null) {
            return true;
        }
        return minPrice <= maxPrice;
    }
    
    @AssertTrue(message = "Số lượng tối thiểu phải nhỏ hơn hoặc bằng số lượng tối đa")
    public boolean isValidQuantityRange() {
        if (minQuantity == null || maxQuantity == null) {
            return true;
        }
        return minQuantity <= maxQuantity;
    }
    
    @AssertTrue(message = "Giảm giá tối thiểu phải nhỏ hơn hoặc bằng giảm giá tối đa")
    public boolean isValidDiscountRange() {
        if (minDiscount == null || maxDiscount == null) {
            return true;
        }
        return minDiscount <= maxDiscount;
    }
    
    @AssertTrue(message = "Ngày bắt đầu phải nhỏ hơn hoặc bằng ngày kết thúc")
    public boolean isValidDateRange() {
        if (startDate == null || endDate == null) {
            return true;
        }
        return !startDate.after(endDate);
    }
}
