package org.example.schoolmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "ID must be not empty")
    @Size(min=8,max = 10,message = "Id must be between 8 to 10 letters")
    private String id;

    @NotEmpty(message = "Name must be not empty")
    @Size(min=5,message = "Name must be mor than 5 letters")
    private String name;

    @NotNull(message = "Age must be not empty")
    @Min(value = 20,message = "Age must be more than or equal 20")
    private int age;

    @NotEmpty(message = "Major must be not empty")
    @Pattern(regexp = "(?i)IS|CS|IT",message = "The major must be either IS or CS or IT")
    private String major;
}
