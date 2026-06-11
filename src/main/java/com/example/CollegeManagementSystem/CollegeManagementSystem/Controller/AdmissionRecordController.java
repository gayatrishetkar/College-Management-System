package com.example.CollegeManagementSystem.CollegeManagementSystem.Controller;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.AdmissionRecordRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.AdmissionRecordResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Service.AdmissionRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/admissionRecords")
public class AdmissionRecordController {

    private final AdmissionRecordService admissionRecordService;

    @GetMapping(path = "/{recordId}")
    public ResponseEntity<AdmissionRecordResponseDTO> findRecordById(@PathVariable Long recordId){
        return ResponseEntity.ok(admissionRecordService.findRecordById(recordId));
    }

    @GetMapping
    public ResponseEntity<List<AdmissionRecordResponseDTO>> findAllRecords(){
        return ResponseEntity.ok(admissionRecordService.findAllRecords());
    }

    @PostMapping
    public ResponseEntity<AdmissionRecordResponseDTO> createARecord(@RequestBody @Valid AdmissionRecordRequestDTO recordRequestDTO){
        return new ResponseEntity<>(admissionRecordService.createARecord(recordRequestDTO), HttpStatus.CREATED);
    }

    @PutMapping(path = "/{recordId}")
    public ResponseEntity<AdmissionRecordResponseDTO> updateAllFields(@RequestBody @Valid AdmissionRecordRequestDTO recordRequestDTO, @PathVariable Long recordId){
        return ResponseEntity.ok(admissionRecordService.updateAllFields(recordRequestDTO, recordId));
    }

    @PatchMapping(path = "/{recordId}")
    public ResponseEntity<AdmissionRecordResponseDTO> updateAdmissionFields(@RequestBody Map<String, Object> updates, @PathVariable Long recordId){
        return ResponseEntity.ok(admissionRecordService.updateAdmissionFields(updates, recordId));
    }

    @DeleteMapping(path = "/{recordId}")
    public ResponseEntity<Boolean> deleteRecordById(@PathVariable Long recordId){
        return ResponseEntity.ok(admissionRecordService.deleteRecordById(recordId));
    }

    @PutMapping(path = "/{recordId}/students/{studentId}")
    public ResponseEntity<AdmissionRecordResponseDTO> assignRecordToStudent(@PathVariable Long recordId, @PathVariable Long studentId){
        return ResponseEntity.ok(admissionRecordService.assignRecordToStudent(recordId, studentId));
    }
}
