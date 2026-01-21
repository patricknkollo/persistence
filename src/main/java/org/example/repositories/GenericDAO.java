package org.example.repositories;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

/**
 * @author Matthias Pleines
 */
public class GenericDAO<T, I extends Serializable> {

    private Class<T> clazz;
    private EntityManager entityManager;

    /**
     * Leerer privater Konstruktur, verhindert öffentliche Instantiierung.
     */
    private GenericDAO() {
        // no action
    }

    /**
     * Default Konstruktor
     *
     * @param clazz         Entity-Klasse, die über das DAO abgefragt werden soll.
     * @param entityManager Der zur Klasse passende Entity-Manager (READ oder
     *                      UPDATE).
     */
    protected GenericDAO(Class<T> clazz, EntityManager entityManager) {
        this();
        this.entityManager = Objects.requireNonNull(entityManager, "Parameter 'entityManager' darf nicht null sein");
        this.clazz = clazz;
    }

    /**
     * Getter für den EntityManager des jeweiligen DAOs.
     *
     * @return eine Instanz des jeweiligen EntityManagers
     */
    protected EntityManager getEntityManager() {
        return this.entityManager;
    }

    /**
     * Getter für die spezifizierte Entity-Klasse des DAO.
     *
     * @return Die spezifizierte Entity-Klasse des DAO.
     */
    protected Class<T> getEntityClass() {
        return this.clazz;
    }

    /*
     * (non-Javadoc)
     *
     * @see de.ba.bub.downloadportal.persist.dao.IGenericDao#findAll()
     */
    public List<T> findAll() {
        TypedQuery<T> q = getEntityManager().createQuery("select c from " + clazz.getSimpleName() + " c", clazz);
        return q.getResultList();
    }

    /*
     * (non-Javadoc)
     *
     * @see de.ba.bub.downloadportal.persist.dao.IGenericDao#findById(java.io.
     * Serializable)
     */
    public T findById(I id) {
        return getEntityManager().find(clazz, id);
    }
}

