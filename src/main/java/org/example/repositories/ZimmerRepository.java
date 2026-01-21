package org.example.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.example.entities.Zimmer;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class ZimmerRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public ZimmerRepository(){}

    public EntityManager getEntityManager(){
        return this.entityManager;
    }
    @Transactional
    public List<Zimmer> getAllZimmer (){
        TypedQuery<Zimmer> query = getEntityManager().createQuery("SELECT z FROM Zimmer z", Zimmer.class);
        return query.getResultList();
    }

    public Zimmer saveZimmer (Zimmer zimmer){
        Query query = getEntityManager().createQuery(
                "INSERT INTO Zimmer ( zimmernummer, gebaeude) VALUES ( :zimmernummer, :gebaeude)");
        query.setParameter("zimmernummer", zimmer.getZimmernummer());
        query.setParameter("gebaeude", zimmer.getGebaeude());
        query.executeUpdate();

        return zimmer;

    }

    public Zimmer saveAZimmer(Zimmer zimmer) {
        Query q = getEntityManager().createQuery(
                " INSERT INTO Zimmer (zimmernummer, gebaeude) " +
                        "VALUES (:zimmernummer, :gebaeude) ");
        q.setParameter("zimmernummer", zimmer.getZimmernummer());
        q.setParameter("gebaeude", zimmer.getGebaeude());
        q.executeUpdate();

        return (Zimmer) q.getSingleResult();
    }

    public Zimmer getZimmerWithZimmerNummer(String nummer){
        TypedQuery<Zimmer>q = getEntityManager().createQuery("select z from Zimmer where zimmernummer =: zimmerNummer", Zimmer.class);
        q.setParameter("zimmernummer", nummer);
        return q.getSingleResult();
    }
}
