package com.example.pet_clinic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pet_clinic.model.Visit;

public interface VisitRepository extends JpaRepository<Visit, Long> {
}
