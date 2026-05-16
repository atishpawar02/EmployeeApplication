package com.springbootweb.tutorial.annotaions;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmployeeSalaryValidator implements ConstraintValidator<EmployeeSalaryValidation, Integer> {
    @Override
    public boolean isValid(Integer salary, ConstraintValidatorContext constraintValidatorContext) {

        return salary >=25000 && salary <=150000;
    }
}
