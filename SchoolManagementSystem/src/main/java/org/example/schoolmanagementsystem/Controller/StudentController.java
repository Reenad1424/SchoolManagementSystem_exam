package org.example.schoolmanagementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiResponse;
import org.example.schoolmanagementsystem.Model.Student;
import org.example.schoolmanagementsystem.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.util.AutoPopulatingList;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @GetMapping("/get")
    public ResponseEntity<?> get(){
        return ResponseEntity.status(200).body(studentService.get());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        studentService.add(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));


    }

    @PutMapping("/put/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid Student student,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if(studentService.update(id,student))
            return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){
        if(studentService.delete(id))
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> studentName(@PathVariable String name){
        if(studentService.studentName(name) != null){
            return ResponseEntity.status(200).body(studentService.studentName(name));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<?> studentMajor(@PathVariable String major){
        if(!major.equalsIgnoreCase("IS")&&!major.equalsIgnoreCase("CS")&&!major.equalsIgnoreCase("IT")){
            return ResponseEntity.status(400).body(new ApiResponse("The Major must be either IS or CS or IT"));
        }
        if(studentService.StudentMajor(major)!=null){
            return ResponseEntity.status(200).body(studentService.StudentMajor(major));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Students not found"));
    }


}
