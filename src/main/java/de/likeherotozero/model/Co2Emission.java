package de.likeherotozero.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "co2_emissions")
@Getter
@Setter
public class Co2Emission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country_name")
    private String countryName;

    @Column(name = "emission_2024")
    private double emission2024;

    @Column(name = "percentage_2024")
    private double percentage2024;
}
