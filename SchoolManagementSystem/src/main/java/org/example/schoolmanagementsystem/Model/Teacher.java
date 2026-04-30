package org.example.schoolmanagementsystem.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {
    @NotEmpty(message = "ID must be not empty")
    @Size(min = 8,max = 10,message ="ID must be between 8 to 10" )
    private String id;

    @NotEmpty(message = "Name must be not empty")
    @Size(min = 5,message = "Name must be greater than 5 letters")
    private String name;

    @NotNull(message = "Salary must be not empty")
    @Positive(message = "Salary must be Positive")
    private double salary;
}
