package org.example.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Data
@ToString
public class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer personid;
    private String nom;
    private String prenom;
    private String email;
    private String street;
    private String stadt;
    private String plz;
    private String land;

    @Column(name = "GEBURTSDATUM")
    private LocalDate geb;
}
