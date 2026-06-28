package com.example.pet_clinic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pet_clinic.model.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
}
