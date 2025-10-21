package com.school.digitisation.repository;

import com.school.digitisation.model.AdministrativeRequest;
import com.school.digitisation.model.AdministrativeRequestStatus;
import com.school.digitisation.model.Student;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministrativeRequestRepository extends JpaRepository<AdministrativeRequest, String> {

  List<AdministrativeRequest> findAllByStudent(Student student);

  List<AdministrativeRequest> findAllByStatus(AdministrativeRequestStatus status);
}
