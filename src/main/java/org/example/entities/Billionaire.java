package org.example.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.validators.IsAPositivNumber;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
//@Builder
public class Billionaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer personid;
    private String prenom;
    private String nom;
    private LocalDate age;

    @IsAPositivNumber
    private int networth;
    private String unite;
    private String pays;
}
