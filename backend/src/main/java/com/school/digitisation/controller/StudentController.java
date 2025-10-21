package com.school.digitisation.controller;

import com.school.digitisation.dto.CreateStudentRequest;
import com.school.digitisation.dto.StudentDto;
import com.school.digitisation.service.StudentService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

  private final StudentService studentService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public StudentDto createStudent(@Valid @RequestBody CreateStudentRequest request) {
    return studentService.createStudent(request);
  }

  @GetMapping
  public List<StudentDto> getStudents() {
    return studentService.getAllStudents();
  }

  @GetMapping("/{id}")
  public StudentDto getStudent(@PathVariable String id) {
    return studentService.getStudentById(id);
  }
}
