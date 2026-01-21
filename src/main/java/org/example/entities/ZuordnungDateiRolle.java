package org.example.entities;

import java.io.Serial;
import java.io.Serializable;

import jakarta.persistence.*;

/**
 * Entity-Klasse für die Tabelle ZUORDNUNGDATEIROLLE in der Datenbank.
 *
 * Da wir eine ausschließlich lesende Anwendung sind, sind die Setter
 * Package-scoped und stehen damit nur für Unittests zur Verfügung.
 */
@Cacheable(value = true)
@Table(name = "ZUORDNUNGDATEIROLLE")
@Entity
public class ZuordnungDateiRolle implements Serializable {

    // Serialisierung wird beim M:N-Zuordnungstabellen anscheinend gebraucht...
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "zuDateiRolleSeq", sequenceName = "ZU_DATEIROLLE_ID_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "zuDateiRolleSeq")
    @Column(name = "ZU_DATEIROLLE_ID")
    private Long id;

    @Column(name = "ZU_DATEI_ID")
    private Long dateiId;

    @Column(name = "ZU_ROLL_ID")
    private Long rolleId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDateiId() {
        return dateiId;
    }

    public void setDateiId(Long dateiId) {
        this.dateiId = dateiId;
    }

    public Long getRolleId() {
        return rolleId;
    }

    public void setRolleId(Long rolleId) {
        this.rolleId = rolleId;
    }
}

