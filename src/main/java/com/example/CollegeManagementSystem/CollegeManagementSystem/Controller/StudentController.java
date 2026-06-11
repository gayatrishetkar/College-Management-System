package com.example.CollegeManagementSystem.CollegeManagementSystem.Controller;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.StudentRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.StudentResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping(path = "/{studentId}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long studentId){
        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@RequestBody @Valid StudentRequestDTO studentDTO){
        return new ResponseEntity<>(studentService.createStudent(studentDTO), HttpStatus.CREATED);
    }

    @PatchMapping(path = "/{studentId}")
    public ResponseEntity<StudentResponseDTO> updateFieldsOfStudent(@PathVariable Long studentId, @RequestBody @Valid Map<String, Object> updates){
        return ResponseEntity.ok(studentService.updateFieldsOfStudent(studentId, updates));
    }

    @PutMapping(path = "/{studentId}")
    public ResponseEntity<StudentResponseDTO> updateAllFieldsOfStudent(@PathVariable Long studentId, @RequestBody @Valid StudentRequestDTO studentDTO){
        return ResponseEntity.ok(studentService.updateAllFieldsOfStudent(studentId, studentDTO));
    }

    @DeleteMapping(path = "/{studentId}")
    public ResponseEntity<Boolean> deleteStudentById(@PathVariable Long studentId){
        return ResponseEntity.ok(studentService.deleteStudentById(studentId));
    }
}
