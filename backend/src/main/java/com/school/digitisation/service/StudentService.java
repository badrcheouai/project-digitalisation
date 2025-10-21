package com.school.digitisation.service;

import com.school.digitisation.dto.CreateStudentRequest;
import com.school.digitisation.dto.StudentDto;
import java.util.List;

public interface StudentService {

  StudentDto createStudent(CreateStudentRequest request);

  List<StudentDto> getAllStudents();

  StudentDto getStudentById(String id);
}
