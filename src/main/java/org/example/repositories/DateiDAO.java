package org.example.repositories;

import jakarta.annotation.Nonnull;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import org.example.dto.MetaDataInputDto;
import org.example.entities.Datei;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Repository als DAO-Klasse für den Zugriff auf Dateien.
 *
 * @author Schneidek084
 * @since DOWNLOAD-211
 */
@Repository
public class DateiDAO extends GenericDAO<Datei, Long> {

    private static final Logger LOGGER = LoggerFactory.getLogger(DateiDAO.class);

    private static final String FROM_DATEI_JOIN_ZUORDNUNG = "FROM Datei d "
            + "INNER JOIN ZuordnungDateiRolle zu ON (zu.dateiId = d.id) ";

    private static final String AND_DATEI_TECH_VALID = "AND (d.techVom IS NULL OR d.techVom <= CURRENT_DATE) "
            + "AND (d.techBis IS NULL OR d.techBis >= CURRENT_DATE) ";

    /**
     * Konstruktor mit den benötigten Beans.
     *
     * @param entityManager für den Zugriff auf die Datenbank.
     */
    public DateiDAO(EntityManager entityManager) {
        super(Datei.class, entityManager);
    }



    /**
     * Ermittelt die Anzahl der öffentlich zugänglichen Dateien.
     *
     * @return Anzahl der öffentlich zugänglichen Dateien.
     */
    public long getNumberOfPublicFiles() {

        String jql = "SELECT count(d) "
                + FROM_DATEI_JOIN_ZUORDNUNG
                + "INNER JOIN Rolle r ON (r.id = zu.rolleId) "
                + "WHERE r.name = 'Public' " + AND_DATEI_TECH_VALID;

        TypedQuery<Long> query = getEntityManager().createQuery(jql, Long.class);
        query.setMaxResults(1);

        long anzahl = query.getSingleResult();
        if (LOGGER.isTraceEnabled()) {
            LOGGER.trace("Anzahl der öffentlichen Dateien erfolgreich geladen: {} Dateien", anzahl);
        }

        return anzahl;
    }

    /**
     * Ermittelt die Datei zu einer Rolle mit bekannter ID.
     *
     * @param roleId   ist die ID für die Rolle des gewünschten Download-Bereichs.
     * @param filename ist der Filename der gesuchten Datei.
     * @return Object mit der gefundenen Datei.
     * @throws ResponseStatusException wenn keine Datei gefunden.
     */
    public @Nonnull Datei getFileForRoleByName(long roleId, String filename) {

        String jql = "SELECT d "
                + FROM_DATEI_JOIN_ZUORDNUNG
                + "WHERE d.name = ?1 " + "AND zu.rolleId = ?2 " + AND_DATEI_TECH_VALID
                + "ORDER BY d.erstellt DESC, d.id DESC";

        TypedQuery<Datei> query = getEntityManager().createQuery(jql, getEntityClass());
        query.setParameter(1, filename);
        query.setParameter(2, roleId);
        query.setMaxResults(1);

        Datei datei = null;
        try {
            datei = query.getSingleResult();
            if (LOGGER.isTraceEnabled()) {
                LOGGER.trace("Datei zur Rolle {} erfolgreich geladen: {}, Länge {} Bytes", roleId, filename,
                        datei.getGroesse());
            }
        } catch (NoResultException ex) {
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("Datei zur Rolle {} konnte nicht ermittelt werden: {}", roleId, filename, ex);
            }
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return datei;
    }

    /**
     * Liefert eine Liste mit Dateien zu einer Rollen-ID.
     *
     * Die Rollen-ID definiert den Download-Bereich und stammt bei privaten
     * Downloads aus dem JWT.
     *
     * @param roleId ist die ID des Rolle zum Download-Bereich.
     * @return die Liste mit den gefundenen Dateien (ggf. leer, niemals NULL).
     */
    public @Nonnull List<Datei> getListOfFilesForRole(long roleId) {

        String jql = "SELECT d "
                + FROM_DATEI_JOIN_ZUORDNUNG
                + "WHERE zu.rolleId = ?1 " + AND_DATEI_TECH_VALID
                + "ORDER BY d.erstellt DESC, d.id DESC";

        TypedQuery<Datei> query = getEntityManager().createQuery(jql, getEntityClass());
        query.setParameter(1, roleId);

        List<Datei> dateien = new ArrayList<>();
        try {
            dateien = query.getResultList();
            dateien = dateien == null ? Collections.emptyList() : dateien;
            if (LOGGER.isTraceEnabled()) {
                LOGGER.trace("Liste mit {} Dateien zur Rolle {} erfolgreich geladen", dateien.size(), roleId);
            }
        } catch (NoResultException ex) {
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("Liste mit Dateien zur Rolle {} konnte nicht ermittelt werden", roleId, ex);
            }
        }
        return dateien;
    }

    public Datei updateDateiByIdThroughMetaData(MetaDataInputDto metaDataInputDto, Long id) {
        Datei result = new Datei();
        result.setTechVom(metaDataInputDto.getTechGueltigVon());
        result.setTechBis(metaDataInputDto.getTechGueltigBis());
        Datei datei = this.findById(id);
        if(datei == null ){
            LOGGER.error("Es gibt keine Datei mit der ID {}", id);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        getEntityManager().merge(datei);
        return result;
    }

}


