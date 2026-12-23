package com.manoj.EmployeeManagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Employee {
    @Id
    @GeneratedValue
    private Long id;
    @NotEmpty
    private String name;
    @Min(value = 18,message = "Age must be above 18")
    @Max(value = 40,message = "Maximum age must be 40")
    private Integer age;
    @NotBlank
    @Pattern(regexp = "^[a-z0-9_.]+@gmail\\.com$",message = "invalid gmail address")
    private String email;
    @Positive
    private Float salary;
}
