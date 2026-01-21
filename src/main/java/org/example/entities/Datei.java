package org.example.entities;

import jakarta.persistence.*;

import java.sql.Blob;
import java.util.Date;

/**
 * Entity-Klasse für die Tabelle DATEI in der Datenbank.
 *
 * Da wir eine ausschließlich lesende Anwendung sind, sind die Setter
 * Package-scoped und stehen damit nur für Unittests zur Verfügung.
 */
// Caching für Datei-Tabelle deaktivieren, da wir den Wert jedesmal live
// ermitteln wollen
@SequenceGenerator(sequenceName = "DATEI_ID_SEQ", name = "ID", allocationSize = 1)
@Cacheable(value = false)
@Table(name = "DATEI")
@Entity
public class Datei {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ID")
    @Column(name = "DATEI_ID")
    private Long id;

    @Column(name = "DATEI_NAME")
    private String name;

    @Column(name = "DATEI_TYP")
    private String typ;

    @Column(name = "DATEI_BESCH")
    private String beschreibung;

    @Column(name = "DATEI_FACH_VOM")
    @Temporal(TemporalType.DATE)
    private Date fachVom;

    @Column(name = "DATEI_FACH_BIS")
    @Temporal(TemporalType.DATE)
    private Date fachBis;

    @Column(name = "DATEI_ERSTELLT")
    @Temporal(TemporalType.DATE)
    private Date erstellt;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "DATEI_DATEN", columnDefinition = "BLOB NOT NULL")
    private Blob daten;

    @Column(name = "DATEI_GROESSE")
    private Long groesse;

    @Column(name = "DATEI_TECH_VOM")
    @Temporal(TemporalType.DATE)
    private Date techVom;

    @Column(name = "DATEI_TECH_BIS")
    @Temporal(TemporalType.DATE)
    private Date techBis;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        this.typ = typ;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public Date getFachVom() {
        return fachVom == null ? null : (Date) fachVom.clone();
    }

    public void setFachVom(Date fachVom) {
        this.fachVom = fachVom == null ? null : (Date) fachVom.clone();
    }

    public Date getFachBis() {
        return fachBis == null ? null : (Date) fachBis.clone();
    }

    public void setFachBis(Date fachBis) {
        this.fachBis = fachBis == null ? null : (Date) fachBis.clone();
    }

    public Date getErstellt() {
        return erstellt == null ? null : (Date) erstellt.clone();
    }

    public void setErstellt(Date erstellt) {
        this.erstellt = erstellt == null ? null : (Date) erstellt.clone();
    }

    public Blob getDaten() {
        return daten;
    }

    public void setDaten(Blob daten) {
        this.daten = daten;
    }

    public Long getGroesse() {
        return groesse;
    }

    public void setGroesse(Long groesse) {
        this.groesse = groesse;
    }

    public Date getTechVom() {
        return techVom == null ? null : (Date) techVom.clone();
    }

    public void setTechVom(Date techVom) {
        this.techVom = techVom == null ? null : (Date) techVom.clone();
    }

    public Date getTechBis() {
        return techBis == null ? null : (Date) techBis.clone();
    }

    public void setTechBis(Date techBis) {
        this.techBis = techBis == null ? null : (Date) techBis.clone();
    }
}

