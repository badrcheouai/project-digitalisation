package com.school.digitisation.service;

import com.school.digitisation.dto.AdministrativeRequestResponse;
import com.school.digitisation.dto.CreateAdministrativeRequestRequest;
import com.school.digitisation.model.AdministrativeRequestStatus;
import java.util.List;

public interface AdministrativeRequestService {

  AdministrativeRequestResponse createRequest(CreateAdministrativeRequestRequest request);

  List<AdministrativeRequestResponse> getRequestsForStudent(String studentId);

  AdministrativeRequestResponse updateStatus(String requestId, AdministrativeRequestStatus status);

  List<AdministrativeRequestResponse> getByStatus(AdministrativeRequestStatus status);
}
