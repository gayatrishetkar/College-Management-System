package com.example.CollegeManagementSystem.CollegeManagementSystem.Service;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.SubjectRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.SubjectResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Subject;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.ProfessorRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.StudentRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.SubjectRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final ModelMapper modelMapper;
    private final ProfessorService professorService;
    private final ProfessorRepository professorRepository;
    private final StudentService studentService;
    private final StudentRepository studentRepository;

    public void subjectExists(Long subjectId){
        if(!subjectRepository.existsById(subjectId))
            throw new ResourceNotFoundException("subject doesnt exist with id : "+subjectId);
    }

    public SubjectResponseDTO getSubjectById(Long subjectId) {
        subjectExists(subjectId);
        return mapToResponse(subjectRepository.findById(subjectId).get());
    }

    public List<SubjectResponseDTO> getAllSubjects() {
        List<Subject> subjects = subjectRepository.findAll();
        return subjects.stream().map(this::mapToResponse).toList();
    }

    public SubjectResponseDTO createSubject(@Valid SubjectRequestDTO body) {
        Subject newSubject = modelMapper.map(body, Subject.class);
        return mapToResponse(subjectRepository.save(newSubject));
    }

    public SubjectResponseDTO updateAllFieldsOfSubject(@Valid SubjectRequestDTO body, Long subjectId) {
        subjectExists(subjectId);
        Subject newSubject =  modelMapper.map(body, Subject.class);
        newSubject.setId(subjectId);
        return mapToResponse(subjectRepository.save(newSubject));
    }

    public SubjectResponseDTO updateFieldsOfSubject(Map<String, Object> updates, Long subjectId) {
        subjectExists(subjectId);
        Subject newSubject = subjectRepository.findById(subjectId).get();
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(Subject.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, newSubject, value);
        });
        return mapToResponse(subjectRepository.save(newSubject));
    }

    public Boolean deleteSubjectWithId(Long subjectId) {
        subjectExists(subjectId);
        Subject subject = subjectRepository.findById(subjectId).get();
        if(subject.getProfessor()!=null){
            subject.getProfessor().getSubjects().remove(subject);
        }
        if(!subject.getStudents().isEmpty()){
            subject.getStudents().forEach(student -> student.getSubjects().remove(subject));
        }
        subjectRepository.deleteById(subjectId);
        return true;
    }

    public SubjectResponseDTO mapToResponse(Subject subject){
        SubjectResponseDTO dto = new SubjectResponseDTO();
        dto.setId(subject.getId());
        dto.setTitle(subject.getTitle());
        if(subject.getProfessor()!=null) {
            dto.setProfessorName(subject.getProfessor().getName());
            dto.setProfessorId(subject.getProfessor().getId());
        }
        dto.setListOfStudents(subject.getStudents().size());
        return dto;
    }

    public SubjectResponseDTO assignSubjectToProf(Long subjectId, Long professorId) {
        subjectExists(subjectId);
        professorService.professorExists(professorId);
        Subject subject = subjectRepository.findById(subjectId).get();
        subject.setProfessor(professorRepository.findById(professorId).get());
        return mapToResponse(subjectRepository.save(subject));
    }

    public SubjectResponseDTO assignSubjectToStudent(Long subjectId, Long studentId) {
        subjectExists(subjectId);
        studentService.studentExists(studentId);
        Subject subject = subjectRepository.findById(subjectId).get();
        subject.getStudents().add(studentRepository.findById(studentId).get());
        return mapToResponse(subjectRepository.save(subject));
    }
}
