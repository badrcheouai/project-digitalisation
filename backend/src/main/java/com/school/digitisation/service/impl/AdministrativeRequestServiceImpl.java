package com.school.digitisation.service.impl;

import com.school.digitisation.dto.AdministrativeRequestResponse;
import com.school.digitisation.dto.CreateAdministrativeRequestRequest;
import com.school.digitisation.dto.StudentDto;
import com.school.digitisation.exception.ResourceNotFoundException;
import com.school.digitisation.model.AdministrativeRequest;
import com.school.digitisation.model.AdministrativeRequestStatus;
import com.school.digitisation.model.Student;
import com.school.digitisation.repository.AdministrativeRequestRepository;
import com.school.digitisation.repository.StudentRepository;
import com.school.digitisation.service.AdministrativeRequestService;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdministrativeRequestServiceImpl implements AdministrativeRequestService {

  private final AdministrativeRequestRepository administrativeRequestRepository;
  private final StudentRepository studentRepository;

  @Override
  @Transactional
  public AdministrativeRequestResponse createRequest(CreateAdministrativeRequestRequest request) {
    Student student = studentRepository.findById(request.studentId())
        .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + request.studentId()));
    AdministrativeRequest entity = AdministrativeRequest.builder()
        .student(student)
        .type(request.type())
        .status(AdministrativeRequestStatus.SUBMITTED)
        .submittedAt(OffsetDateTime.now())
        .lastUpdatedAt(OffsetDateTime.now())
        .comment(request.comment())
        .build();
    AdministrativeRequest saved = administrativeRequestRepository.save(entity);
    return toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<AdministrativeRequestResponse> getRequestsForStudent(String studentId) {
    Student student = studentRepository.findById(studentId)
        .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + studentId));
    return administrativeRequestRepository.findAllByStudent(student).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional
  public AdministrativeRequestResponse updateStatus(String requestId, AdministrativeRequestStatus status) {
    AdministrativeRequest existing = administrativeRequestRepository.findById(requestId)
        .orElseThrow(() -> new ResourceNotFoundException("Administrative request not found with id " + requestId));
    existing.setStatus(status);
    existing.setLastUpdatedAt(OffsetDateTime.now());
    AdministrativeRequest saved = administrativeRequestRepository.save(existing);
    return toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<AdministrativeRequestResponse> getByStatus(AdministrativeRequestStatus status) {
    return administrativeRequestRepository.findAllByStatus(status).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  private AdministrativeRequestResponse toResponse(AdministrativeRequest request) {
    Student student = request.getStudent();
    StudentDto studentDto = new StudentDto(
        student.getId(),
        student.getRegistrationNumber(),
        student.getFirstName(),
        student.getLastName(),
        student.getEmail(),
        student.getProgram()
    );
    return new AdministrativeRequestResponse(
        request.getId(),
        request.getType(),
        request.getStatus(),
        request.getSubmittedAt(),
        request.getLastUpdatedAt(),
        request.getComment(),
        studentDto
    );
  }
}
