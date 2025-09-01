package com.example.annotation;

import com.example.validator.CustomEmailValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {CustomEmailValidator.class})
public @interface EmailValidator {

    String message() default "Invalid Email Id";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
