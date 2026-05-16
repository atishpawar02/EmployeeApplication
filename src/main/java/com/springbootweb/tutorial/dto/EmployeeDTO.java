package com.springbootweb.tutorial.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.springbootweb.tutorial.annotaions.EmployeeRoleValidation;
import com.springbootweb.tutorial.annotaions.EmployeeSalaryValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotEmpty(message = "Name cannot be empty")// This annotation ensures that the name field is not empty. If the user tries to submit an empty name, a validation error will occur with the specified message.
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")//This validates that the name provided by the user is between 2 and 50 characters long. If the name is too short or too long, a validation error will be triggered with the specified message.
    private String name;

    @Email(message = "Email should be valid")// This annotation ensures that the email field contains a valid email address. If the user submits an invalid email format, a validation error will occur with the specified message.
    private String email;

    @Max(value = 60, message = "Age must be less than or equal to 60")// This annotation validates that the age provided by the user is less than or equal to 60. If the age exceeds this limit, a validation error will be triggered with the specified message.
    @Min(value = 21, message = "Age must be greater than or equal to 21")// This annotation ensures that the age provided by the user is greater than or equal to 18. If the age is below this threshold, a validation error will occur with the specified message.
    private Integer age;

    @PastOrPresent(message = "Date of joining cannot be in the future")// This annotation ensures that the dateOfJoining field contains a date that is either in the past or present. If the user submits a future date, a validation error will occur with the specified message.
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee must be active")// This annotation validates that the isActive field is true. If the user submits false for this field, a validation error will be triggered with the specified message.
    @JsonProperty("isActive")
    private boolean isActive;

    @NotBlank(message = "Role cannot be blank")// This annotation ensures that the role field is not blank. If the user tries to submit a blank role, a validation error will occur with the specified message.
    //@Pattern(regexp = "^(ROLE_ADMIN|ROLE_USER)$", message = "Role must be either ROLE_ADMIN or ROLE_USER")// This annotation validates that the role provided by the user matches either "ROLE_ADMIN" or "ROLE_USER". If the role does not match this pattern, a validation error will be triggered with the specified message.
    @EmployeeRoleValidation
    private String role;

    @NotNull
    @Positive(message = "Salary must be a positive number")// This annotation ensures that the salary field is not null and contains a positive number. If the user submits a null value or a non-positive number for salary, a validation error will occur with the specified message.
    @EmployeeSalaryValidation
    private Integer salary;


}
