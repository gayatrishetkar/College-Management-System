package com.example.CollegeManagementSystem.CollegeManagementSystem.Service;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.ProfessorRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.ProfessorResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Professor;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Subject;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.ProfessorRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.StudentRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ModelMapper modelMapper;
    private final StudentService studentService;
    private final StudentRepository studentRepository;

    public void professorExists(Long professorId){
        if(!professorRepository.existsById(professorId))
            throw new ResourceNotFoundException("Professor doesnt exist with id : "+professorId);
    }

    public ProfessorResponseDTO getProfessorById(Long professorId) {
        professorExists(professorId);
        return mapToResponse(professorRepository.findById(professorId).get());
    }

    public List<ProfessorResponseDTO> getAllProfessors() {
        List<Professor> professors = professorRepository.findAll();
        return professors.stream().map(this::mapToResponse).toList();
    }

    public ProfessorResponseDTO createProfessor(@Valid ProfessorRequestDTO prof) {
        Professor professor = modelMapper.map(prof, Professor.class);
        return mapToResponse(professorRepository.save(professor));
    }

    public ProfessorResponseDTO updateAllFieldsOfProfessor(@Valid ProfessorRequestDTO professor, Long professorId) {
        professorExists(professorId);
        Professor newProfessor = modelMapper.map(professor, Professor.class);
        newProfessor.setId(professorId);
        return mapToResponse(professorRepository.save(newProfessor));
    }

    public ProfessorResponseDTO updateFieldsOfProfessor(@Valid Map<String, Object> updates, Long professorId) {
        professorExists(professorId);
        Professor existingProf = professorRepository.findById(professorId).get();
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(Professor.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, existingProf, value);
        });
        return mapToResponse(professorRepository.save(existingProf));
    }

    public Boolean deleteProfessorById(Long professorId) {
        professorExists(professorId);
        Professor professor = professorRepository.findById(professorId).get();
        professor.getStudents().forEach(student -> student.getProfessors().remove(professor));
        professor.getSubjects().forEach(subject -> subject.setProfessor(null));
        professorRepository.deleteById(professorId);
        return true;
    }

    public ProfessorResponseDTO mapToResponse(Professor professor){
        ProfessorResponseDTO dto = new ProfessorResponseDTO();
        dto.setId(professor.getId());
        dto.setName(professor.getName());
        dto.setSubjects(professor.getSubjects().stream().map(Subject::getTitle).toList());
        dto.setTotalStudents(professor.getStudents().size());
        return dto;
    }

    public ProfessorResponseDTO assignProfToStudent(Long professorId, Long studentId) {
        studentService.studentExists(studentId);
        professorExists(professorId);
        Professor professor = professorRepository.findById(professorId).get();
        if(professor.getStudents().contains(studentRepository.findById(studentId).get()))
            throw new IllegalArgumentException("Student with id : "+studentId+" already is assigned to Professor : "+professorId);
        professor.getStudents().add(studentRepository.findById(studentId).get());
        return mapToResponse(professorRepository.save(professor));
    }
}
