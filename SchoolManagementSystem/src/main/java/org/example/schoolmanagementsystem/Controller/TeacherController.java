package org.example.schoolmanagementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiResponse;
import org.example.schoolmanagementsystem.Model.Teacher;
import org.example.schoolmanagementsystem.Service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;




    @GetMapping("/get")
    public ResponseEntity<?> get(){
        return ResponseEntity.status(200).body(teacherService.get());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        teacherService.add(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added successfully"));


    }

    @PutMapping("/put/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid Teacher teacher,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if(teacherService.update(id,teacher))
            return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){
        if(teacherService.delete(id))
            return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> teacherById(@PathVariable String id){
        if(teacherService.teacherName(id) != null){
            return ResponseEntity.status(200).body(teacherService.teacherName(id));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }


    @GetMapping("/salary/{salary}")
    public ResponseEntity<?> teachersBySalary(@PathVariable double salary){
        if(salary<=0){
            return ResponseEntity.status(400).body(new ApiResponse("Salary must be greater than 0"));
        }
        if(teacherService.TeacherSalary(salary)!=null){
            return ResponseEntity.status(200).body(teacherService.TeacherSalary(salary));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teachers not found"));
    }
}
