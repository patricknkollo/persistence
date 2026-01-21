package org.example.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.example.entities.ZuordnungDateiRolle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ZuordnungDateiRolleDAO extends GenericDAO<ZuordnungDateiRolle, Long>{
    private static final Logger LOGGER = LoggerFactory.getLogger(ZuordnungDateiRolleDAO.class);

    public ZuordnungDateiRolleDAO(EntityManager entityManager) {
        super(ZuordnungDateiRolle.class, entityManager);
    }

    /**
     * Mit dieser Methode kann die Liste von ZuordnungDateiRolle, die zu einer Datei verbunden sind, ermitteln
     * @param id sollte die Datei Id entsprechen
     * @return List<ZuordnungDateiRolle>
     */
    public List<ZuordnungDateiRolle> getZuordnungDateiRollenByDateiId(Long id){ //done
        TypedQuery<ZuordnungDateiRolle> q = getEntityManager().createQuery(
                "SELECT zu FROM ZuordnungDateiRolle zu Where zu.dateiId = :id ",
                ZuordnungDateiRolle.class);
        q.setParameter("id", id);
        if (LOGGER.isTraceEnabled()) {
            LOGGER.trace("ZuordnungDateiRolle List von Datei mit id {} erfolgreich geladen", id);
        }
        return q.getResultList();
    }

    /**
     * Ermöglicht das Speichern eines "ZuordnungDateiRolles"
     * @param zuordnungDateiRolle
     * @return
     */
    public ZuordnungDateiRolle saveZuordnungDateiRolle(ZuordnungDateiRolle zuordnungDateiRolle) { //done
        getEntityManager().persist(zuordnungDateiRolle);
        return zuordnungDateiRolle;
    }

    /**
     * Ermöglicht das Update eines oder mehrere ZuordnungDatei im Anhang eines gegebenen DateiId
     * @param dateiId
     * @return @List of ZuordnungDateiRolle
     */
    public List<ZuordnungDateiRolle> deleteZuordnungDateiRolleByDateiId(Long dateiId, Long RolleId) { //done
        List<ZuordnungDateiRolle> result = this.getZuordnungDateiRollenByDateiId(dateiId);
        if(!result.isEmpty()) {
            Query query1 = getEntityManager().createQuery(
                    " DELETE FROM  ZuordnungDateiRolle " +
                            "WHERE dateiId =: dateiid AND rolleId = :rolleid");
            query1.setParameter("dateiid", dateiId);
            query1.setParameter("rolleid", RolleId);

            try {
                int rowsAffected = query1.executeUpdate();
                if (LOGGER.isTraceEnabled()) {
                    LOGGER.trace("Rows affected: {}", rowsAffected);
                }
            } catch (
                    NoResultException ex) {
                if (LOGGER.isDebugEnabled()) {
                    LOGGER.debug("Rolle konnte nicht ermittelt werden", ex);
                    ex.printStackTrace();
                }
            }
        }
        return result;
    }
}
