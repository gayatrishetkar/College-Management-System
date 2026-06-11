package com.example.CollegeManagementSystem.CollegeManagementSystem.Service;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.AdmissionRecordRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.AdmissionRecordResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.StudentResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.AdmissionRecord;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Student;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.AdmissionRecordRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.StudentRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class AdmissionRecordService {

    private final AdmissionRecordRepository admissionRecordRepository;
    private final ModelMapper modelMapper;
    private final StudentRepository studentRepository;
    private final StudentService studentService;

    public void recordExists(Long id){
        if(!admissionRecordRepository.existsById(id))
            throw new ResourceNotFoundException("Admission record not found with id : "+id);
    }

    public AdmissionRecordResponseDTO findRecordById(Long recordId) {
        recordExists(recordId);
        return mapToResponse(admissionRecordRepository.findById(recordId).get());
    }

    public AdmissionRecordResponseDTO mapToResponse(AdmissionRecord record){
        AdmissionRecordResponseDTO dto = new AdmissionRecordResponseDTO();
        dto.setId(record.getId());
        if(record.getStudent()!=null) {
            dto.setStudentId(record.getStudent().getId());
            dto.setStudentName(record.getStudent().getName());
        }
        dto.setFees(record.getFees());
        return dto;
    }

    public List<AdmissionRecordResponseDTO> findAllRecords() {
        List<AdmissionRecord> records = admissionRecordRepository.findAll();
        return records.stream().map(this::mapToResponse).toList();
    }

    public AdmissionRecordResponseDTO createARecord(@Valid AdmissionRecordRequestDTO recordRequestDTO) {
        if (recordRequestDTO.getStudentId()!=null && admissionRecordRepository.existsByStudentId(recordRequestDTO.getStudentId())) {
            throw new RuntimeException(
                    "Admission record already exists for student id : "
                            + recordRequestDTO.getStudentId());
        }
        AdmissionRecord record = new AdmissionRecord();
        record.setFees(recordRequestDTO.getFees());
        if(recordRequestDTO.getStudentId()!=null) {
            Student student = studentRepository.findById(recordRequestDTO.getStudentId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Student not found with id : " + recordRequestDTO.getStudentId()));
            record.setStudent(student);
        }
        AdmissionRecord savedRecord = admissionRecordRepository.save(record);

        return mapToResponse(savedRecord);
    }

    public AdmissionRecordResponseDTO updateAllFields(@Valid AdmissionRecordRequestDTO recordRequestDTO, Long recordId) {
        recordExists(recordId);
        AdmissionRecord record = modelMapper.map(recordRequestDTO, AdmissionRecord.class);
        record.setId(recordId);
        return mapToResponse(admissionRecordRepository.save(record));
    }

    public AdmissionRecordResponseDTO updateAdmissionFields(Map<String, Object> updates, Long recordId) {
        recordExists(recordId);
        AdmissionRecord existingRecord = admissionRecordRepository.findById(recordId).get();
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(AdmissionRecord.class, field);
            fieldToBeUpdated.setAccessible(true);
            if(fieldToBeUpdated.getType().equals(BigDecimal.class)) {
                value = new BigDecimal(value.toString());
            }
            ReflectionUtils.setField(fieldToBeUpdated, existingRecord, value);
        });
        return mapToResponse(admissionRecordRepository.save(existingRecord));
    }

    public Boolean deleteRecordById(Long recordId) {
        recordExists(recordId);
        admissionRecordRepository.deleteById(recordId);
        return true;
    }

    public AdmissionRecordResponseDTO assignRecordToStudent(Long recordId, Long studentId) {
        studentService.studentExists(studentId);
        recordExists(recordId);
        AdmissionRecord record = admissionRecordRepository.findById(recordId).get();
        if(record.getStudent() != null)
            throw new RuntimeException("student already assigned to this record");
        record.setStudent(studentRepository.findById(studentId).get());
        return mapToResponse(admissionRecordRepository.save(record));
    }
}
