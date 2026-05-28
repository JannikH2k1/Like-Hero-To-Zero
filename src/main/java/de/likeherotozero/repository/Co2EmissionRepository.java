package de.likeherotozero.repository;

import de.likeherotozero.model.Co2Emission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Co2EmissionRepository extends JpaRepository<Co2Emission, Long> {

    List<Co2Emission> findByCountryNameContainingIgnoreCase(String countryName);

}