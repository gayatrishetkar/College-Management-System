package com.example.CollegeManagementSystem.CollegeManagementSystem.Service;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.StudentRequestDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Dto.StudentResponseDTO;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Professor;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Student;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Subject;
import com.example.CollegeManagementSystem.CollegeManagementSystem.Repository.StudentRepository;
import com.example.CollegeManagementSystem.CollegeManagementSystem.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.sql.Struct;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public void studentExists(Long studentId){
        if(!studentRepository.existsById(studentId))
            throw new ResourceNotFoundException("Student doesnt exist with id : "+studentId);
    }

    public StudentResponseDTO getStudentById(Long studentId) {
        studentExists(studentId);
        return mapToResponse(studentRepository.findById(studentId).get());
    }

    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public StudentResponseDTO createStudent(StudentRequestDTO studentDTO) {
        Student student = modelMapper.map(studentDTO, Student.class);
        return mapToResponse(studentRepository.save(student));
    }

    public StudentResponseDTO updateFieldsOfStudent(Long studentId, Map<String, Object> updates) {
        studentExists(studentId);
        Student student = studentRepository.findById(studentId).get();
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(Student.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, student, value);
        });
        return mapToResponse(studentRepository.save(student));
    }

    public StudentResponseDTO updateAllFieldsOfStudent(Long studentId, StudentRequestDTO studentDTO) {
        studentExists(studentId);
        Student updatedStudent = modelMapper.map(studentDTO, Student.class);
        updatedStudent.setId(studentId);
        studentRepository.save(updatedStudent);
        return mapToResponse(updatedStudent);
    }

    public Boolean deleteStudentById(Long studentId) {
        studentExists(studentId);
        Student student = studentRepository.findById(studentId).get();
        student.getProfessors().forEach(professor -> professor.getStudents().remove(student));
        student.getSubjects().forEach(subject -> subject.getStudents().remove(student));
        studentRepository.deleteById(studentId);
        return true;
    }

    public StudentResponseDTO mapToResponse(Student student){
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setProfessors(student.getProfessors().stream().map(Professor::getName).toList());
        dto.setSubjects(student.getSubjects().stream().map(Subject::getTitle).toList());
        return dto;
    }
}
