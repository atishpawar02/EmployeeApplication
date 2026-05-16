package com.springbootweb.tutorial.annotaions;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {EmployeeSalaryValidator.class})
public @interface EmployeeSalaryValidation {
    String message() default "Invalid salary, salary must be between 25000 to 150000";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
