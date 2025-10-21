package com.school.digitisation.service.impl;

import com.school.digitisation.dto.CreateStudentRequest;
import com.school.digitisation.dto.StudentDto;
import com.school.digitisation.exception.ResourceNotFoundException;
import com.school.digitisation.model.Student;
import com.school.digitisation.repository.StudentRepository;
import com.school.digitisation.service.StudentService;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

  private final StudentRepository studentRepository;

  @Override
  @Transactional
  public StudentDto createStudent(CreateStudentRequest request) {
    Student student = Student.builder()
        .registrationNumber(request.registrationNumber())
        .firstName(request.firstName())
        .lastName(request.lastName())
        .email(request.email())
        .program(request.program())
        .build();
    Student saved = studentRepository.save(student);
    return toDto(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<StudentDto> getAllStudents() {
    return studentRepository.findAll().stream()
        .map(this::toDto)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional(readOnly = true)
  public StudentDto getStudentById(String id) {
    return studentRepository.findById(id)
        .map(this::toDto)
        .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
  }

  private StudentDto toDto(Student student) {
    return new StudentDto(
        student.getId(),
        student.getRegistrationNumber(),
        student.getFirstName(),
        student.getLastName(),
        student.getEmail(),
        student.getProgram()
    );
  }
}
