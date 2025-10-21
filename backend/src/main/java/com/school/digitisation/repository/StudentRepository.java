package com.school.digitisation.repository;

import com.school.digitisation.model.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {

  Optional<Student> findByRegistrationNumber(String registrationNumber);

  Optional<Student> findByEmail(String email);
}
