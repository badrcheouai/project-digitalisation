package com.school.digitisation.controller;

import com.school.digitisation.dto.AdministrativeRequestResponse;
import com.school.digitisation.dto.CreateAdministrativeRequestRequest;
import com.school.digitisation.model.AdministrativeRequestStatus;
import com.school.digitisation.service.AdministrativeRequestService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/administrative-requests")
@RequiredArgsConstructor
public class AdministrativeRequestController {

  private final AdministrativeRequestService administrativeRequestService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public AdministrativeRequestResponse createRequest(
      @Valid @RequestBody CreateAdministrativeRequestRequest request) {
    return administrativeRequestService.createRequest(request);
  }

  @GetMapping("/student/{studentId}")
  public List<AdministrativeRequestResponse> getRequestsForStudent(@PathVariable String studentId) {
    return administrativeRequestService.getRequestsForStudent(studentId);
  }

  @PutMapping("/{id}/status")
  public AdministrativeRequestResponse updateStatus(
      @PathVariable String id,
      @RequestParam AdministrativeRequestStatus status) {
    return administrativeRequestService.updateStatus(id, status);
  }

  @GetMapping
  public List<AdministrativeRequestResponse> getByStatus(
      @RequestParam AdministrativeRequestStatus status) {
    return administrativeRequestService.getByStatus(status);
  }
}
