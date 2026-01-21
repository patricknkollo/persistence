package org.example.repositories;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.entities.Person;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public PersonRepository() {}

    protected EntityManager getEntityManager() {
        return this.entityManager;
    }

    public List<Person> getPersonsListeSortiert() {
        TypedQuery<Person> q = getEntityManager().createQuery(
                "SELECT p land FROM Person p ORDER BY p.nom",
                Person.class);

        return q.getResultList();
    }

    public List<Person> getPersonByName(String nom) {
        TypedQuery<Person> q = getEntityManager().createQuery(
                "SELECT p land FROM Person p WHERE p.nom = :name",
                Person.class);
        q.setParameter("name", nom);

        return q.getResultList();
    }

    public Person findById(Integer id) {
        TypedQuery<Person> q = getEntityManager().createQuery(
                "SELECT p land FROM Person p WHERE p.id = :id",
                Person.class);
        q.setParameter("id", id);

        return q.getSingleResult();
    }
}
