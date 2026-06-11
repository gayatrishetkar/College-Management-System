package com.example.CollegeManagementSystem.CollegeManagementSystem.Controller;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.ProfessorRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.ProfessorResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Service.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/professors")
public class ProfessorController {

    private final ProfessorService professorService;

    @GetMapping(path = "/{professorId}")
    public ResponseEntity<ProfessorResponseDTO> getProfessorById(@PathVariable Long professorId){
        return ResponseEntity.ok(professorService.getProfessorById(professorId));
    }

    @GetMapping
    public ResponseEntity<List<ProfessorResponseDTO>> getAllProfessors(){
        return ResponseEntity.ok(professorService.getAllProfessors());
    }

    @PostMapping
    public ResponseEntity<ProfessorResponseDTO> createProfessor(@RequestBody @Valid ProfessorRequestDTO prof){
        return new ResponseEntity<>(professorService.createProfessor(prof), HttpStatus.CREATED);
    }

    @PutMapping(path = "/{professorId}")
    public ResponseEntity<ProfessorResponseDTO> updateAllFieldsOfProfessor(@RequestBody @Valid ProfessorRequestDTO professor, @PathVariable Long professorId){
        return ResponseEntity.ok(professorService.updateAllFieldsOfProfessor(professor, professorId));
    }

    @PatchMapping(path = "/{professorId}")
    public ResponseEntity<ProfessorResponseDTO> updateFieldsOfProfessor(@RequestBody @Valid Map<String, Object> updates, @PathVariable Long professorId){
        return ResponseEntity.ok(professorService.updateFieldsOfProfessor(updates, professorId));
    }

    @DeleteMapping(path = "/{professorId}")
    public ResponseEntity<Boolean> deleteProfessorById(@PathVariable Long professorId){
        return ResponseEntity.ok(professorService.deleteProfessorById(professorId));
    }

    @PutMapping(path = "/{professorId}/students/{studentId}")
    public ResponseEntity<ProfessorResponseDTO> assignProfToStudent(@PathVariable Long professorId, @PathVariable Long studentId){
        return ResponseEntity.ok(professorService.assignProfToStudent(professorId, studentId));
    }
}
