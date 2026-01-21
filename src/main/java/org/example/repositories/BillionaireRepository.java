package org.example.repositories;

import org.example.entities.Billionaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BillionaireRepository extends JpaRepository<Billionaire, Integer>, CrudRepository<Billionaire, Integer> {

    @Query(value = "select billionaire.personid, billionaire.prenom, billionaire.nom, billionaire.age, billionaire.networth, billionaire.unite, billionaire.pays" +
            "       from billionaire " +
            "       where billionaire.pays = :country", nativeQuery = true)
    public List<Billionaire> findPersonByCountry(String country);

    @Query(value = "select billionaire.personid, billionaire.prenom, billionaire.nom, billionaire.age, billionaire.networth, billionaire.unite, billionaire.pays  " +
            "from billionaire  " +
            "order by billionaire.networth desc " +
            "limit 10", nativeQuery = true)
    public List<Billionaire> findTopTen();

    @Query(value = "select billionaire.personid, billionaire.prenom, billionaire.nom, billionaire.age, billionaire.networth, billionaire.unite, billionaire.pays " +
            "from billionaire " +
            "where billionaire.pays in ('nigeria', 'rsa', 'egypt', 'morroco', 'tunisia', 'cameroon', 'ivory cost', 'senegal', 'algeria', 'south africa', " +
            " 'kenya' ) " , nativeQuery = true)
    public List<Billionaire> selectAfrica();

    @Query(value = "select billionaire.personid, billionaire.prenom, billionaire.nom, billionaire.age, billionaire.networth, billionaire.unite, billionaire.pays " +
            "from billionaire " +
            "where billionaire.pays in ('usa') " , nativeQuery = true)
    public List<Billionaire> selectUsa();

    @Query(value = "select billionaire.personid, billionaire.prenom, billionaire.nom, billionaire.age, billionaire.networth, billionaire.unite, billionaire.pays " +
            "from billionaire " +
            "where billionaire.personid = :id " , nativeQuery = true)
    public Optional<Billionaire> selectBillionaireById(@Param("id") Integer id);
}
