package vn.iotstar.Validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UsernameValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidUsername {
    String message() default "Tên đăng nhập chỉ được chứa chữ cái, số và dấu gạch dưới";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
