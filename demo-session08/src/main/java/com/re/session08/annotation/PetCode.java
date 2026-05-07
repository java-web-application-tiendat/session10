package com.re.session08.annotation;

import com.re.session08.validator.PetCodeValidator;
import jakarta.validation.Constraint;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PetCodeValidator.class)
@Documented
public @interface PetCode {
    String mesage() default "bat buoc bat dau tu PET_";
    class <?>[] groups() default
}
