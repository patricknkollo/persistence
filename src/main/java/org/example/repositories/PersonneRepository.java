package org.example.repositories;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.example.entities.Personne;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class PersonneRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public PersonneRepository() {}

    protected EntityManager getEntityManager() {
        return this.entityManager;
    }

    public List<Personne> getPersonsListeSortiert() {
        TypedQuery<Personne> q = getEntityManager().createQuery(
                "SELECT p land FROM Personne p ORDER BY p.nom",
                Personne.class);
        return q.getResultList();
    }

    public List<Personne> getPersonByName(String nom) {
        TypedQuery<Personne> q = getEntityManager().createQuery(
                "SELECT p land FROM Personne p WHERE p.nom = :name",
                Personne.class);
        q.setParameter("name", nom);
        return q.getResultList();
    }

    public Personne findById(Integer id) {
        TypedQuery<Personne> q = getEntityManager().createQuery(
                "SELECT p land FROM Personne p WHERE p.id = :id",
                Personne.class);
        q.setParameter("id", id);
        return q.getSingleResult();
    }

    /**
     * findById(Integer id) et findById2(Integer id) fonctionnent exactement de la même maniere
     * @param id
     * @return
     */
    public Personne findById2(Integer id) {
        return entityManager.find(Personne.class, id);
    }

    public Personne deletePersonById(Integer id) {
        TypedQuery<Personne> q = getEntityManager().createQuery(
                "DELETE FROM Personne p WHERE p.id = :id",
                Personne.class);
        q.setParameter("id", id);
        return q.getSingleResult();
    }

    public Personne updatePersonById(Integer id, Personne person) {
        Query q = getEntityManager().createQuery(
                " UPDATE Personne p " +
                        " SET p.nom = :nom, p.prenom= :prenom ," +
                        " p.email = :email, p.street= :street ," +
                        " p.stadt = :stadt, p.plz= :plz ," +
                        " p.land = :land, p.geb= :geb " +
                        " WHERE p.personid = : id ");
        q.setParameter("id", id);
        q.setParameter("nom", person.getNom());
        q.setParameter("prenom", person.getPrenom());
        q.setParameter("email", person.getEmail());
        q.setParameter("stadt", person.getStadt());
        q.setParameter("street", person.getStreet());
        q.setParameter("land", person.getLand());
        q.setParameter("geb", person.getGeb());
        q.setParameter("plz", person.getPlz());
        q.executeUpdate();

        /*
        * "email": "nkollopatrick@yahoo.fr",
    "street": "Beckerskamp 17",
    "stadt": "Essen",
    "plz": "45276",
    "land": "Deutschland",
    "geb": "1989-08-17"
    * */

        return person;
    }
    @Modifying
    public Personne savePerson(Personne person) {
        Query q = getEntityManager().createQuery(
                " INSERT INTO Personne (nom, prenom, email, stadt, street, land, geb, plz) " +
                        "VALUES (:nom, :prenom, :email, :stadt, :street, :land, :geb, :plz) ");
        q.setParameter("nom", person.getNom());
        q.setParameter("prenom", person.getPrenom());
        q.setParameter("email", person.getEmail());
        q.setParameter("stadt", person.getStadt());
        q.setParameter("street", person.getStreet());
        q.setParameter("land", person.getLand());
        q.setParameter("geb", person.getGeb());
        q.setParameter("plz", person.getPlz());
        q.executeUpdate();

       // return (Personne) q.getSingleResult();
        return person;
    }

    @Transactional
    public int deleteAll() {
        Query query = entityManager.createQuery("DELETE FROM Personne p");
        return query.executeUpdate();
    }
}
