package com.re.session08.validator;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PetCodeValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface PetCode {
    String message() default "Mã thú cưng phải bắt đầu bằng 'PET_'";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
