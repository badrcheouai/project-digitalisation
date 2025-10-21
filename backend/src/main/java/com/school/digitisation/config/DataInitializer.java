package com.school.digitisation.config;

import com.school.digitisation.model.Student;
import com.school.digitisation.repository.StudentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

  private final StudentRepository studentRepository;

  @Bean
  CommandLineRunner seedStudents() {
    return args -> {
      if (studentRepository.count() == 0) {
        List<Student> students = List.of(
            Student.builder()
                .registrationNumber("CNE001")
                .firstName("Sara")
                .lastName("Bennani")
                .email("sara.bennani@example.com")
                .program("Cycle Ingenieur")
                .build(),
            Student.builder()
                .registrationNumber("CNE002")
                .firstName("Youssef")
                .lastName("Alaoui")
                .email("youssef.alaoui@example.com")
                .program("Cycle Ingenieur")
                .build()
        );
        studentRepository.saveAll(students);
      }
    };
  }
}
