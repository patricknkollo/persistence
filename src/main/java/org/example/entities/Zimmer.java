package org.example.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@ToString
public class Zimmer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer zimmerid;
    private String zimmernummer;
    private String gebaeude;
}
