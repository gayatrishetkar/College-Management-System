package com.example.CollegeManagementSystem.CollegeManagementSystem.Controller;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.SubjectRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.SubjectResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Service.SubjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    @GetMapping(path = "/{subjectId}")
    public ResponseEntity<SubjectResponseDTO> getSubjectById(@PathVariable Long subjectId){
        return ResponseEntity.ok(subjectService.getSubjectById(subjectId));
    }

    @GetMapping
    public ResponseEntity<List<SubjectResponseDTO>> getAllSubjects(){
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @PostMapping
    public ResponseEntity<SubjectResponseDTO> createSubject(@RequestBody @Valid SubjectRequestDTO body){
       return new ResponseEntity<>(subjectService.createSubject(body), HttpStatus.CREATED);
    }

    @PutMapping(path = "/{subjectId}")
    public ResponseEntity<SubjectResponseDTO> updateAllFieldsOfSubject(@RequestBody @Valid SubjectRequestDTO body, @PathVariable Long subjectId){
        return ResponseEntity.ok(subjectService.updateAllFieldsOfSubject(body, subjectId));
    }

    @PatchMapping(path = "/{subjectId}")
    public ResponseEntity<SubjectResponseDTO> updateFieldsOfSubject(@RequestBody Map<String, Object> updates, @PathVariable Long subjectId){
        return ResponseEntity.ok(subjectService.updateFieldsOfSubject(updates, subjectId));
    }

    @DeleteMapping(path = "/{subjectId}")
    public ResponseEntity<Boolean> deleteSubjectWithId(@PathVariable Long subjectId){
        return ResponseEntity.ok(subjectService.deleteSubjectWithId(subjectId));
    }

    @PutMapping(path = "/{subjectId}/professors/{professorId}")
    public ResponseEntity<SubjectResponseDTO> assignSubjectToProf(@PathVariable Long subjectId, @PathVariable Long professorId){
        return ResponseEntity.ok(subjectService.assignSubjectToProf(subjectId, professorId));
    }

    @PutMapping(path = "/{subjectId}/students/{studentId}")
    public ResponseEntity<SubjectResponseDTO> assignSubjectToStudent(@PathVariable Long subjectId, @PathVariable Long studentId){
        return ResponseEntity.ok(subjectService.assignSubjectToStudent(subjectId, studentId));
    }
}
