package org.example.labo3.repositories;

import org.example.labo3.entities.Specimen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpecimenRepository extends JpaRepository<Specimen, Long> {

}