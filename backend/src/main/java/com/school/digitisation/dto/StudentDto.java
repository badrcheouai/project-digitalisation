package com.school.digitisation.dto;

public record StudentDto(
    String id,
    String registrationNumber,
    String firstName,
    String lastName,
    String email,
    String program
) {}
