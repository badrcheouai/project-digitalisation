package com.school.digitisation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "administrative_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdministrativeRequest {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "student_id")
  private Student student;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 40)
  private AdministrativeRequestType type;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private AdministrativeRequestStatus status;

  @Column(nullable = false)
  private OffsetDateTime submittedAt;

  @Column
  private OffsetDateTime lastUpdatedAt;

  @Column(columnDefinition = "text")
  private String comment;
}
