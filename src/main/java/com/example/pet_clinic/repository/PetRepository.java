package com.example.pet_clinic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pet_clinic.model.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {
}
