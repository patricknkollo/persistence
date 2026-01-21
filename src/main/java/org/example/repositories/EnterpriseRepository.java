package org.example.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.dto.EnterpriseDto;
import org.example.entities.Enterprise;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnterpriseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Enterprise> getAllEnterprises(){
        TypedQuery<Enterprise> query = entityManager.createQuery("SELECT e FROM Enterprise e", Enterprise.class);
        return query.getResultList();
    }

    public List<EnterpriseDto> getAllEnterprisesNameAndLocationDto(){
        List<EnterpriseDto> result = new ArrayList<>();
        TypedQuery<Enterprise> query = entityManager.createQuery("SELECT e FROM Enterprise e", Enterprise.class);
        query.getResultList().forEach(enterprise -> {
            EnterpriseDto enterpriseDto = mapToDto(enterprise);
            result.add(enterpriseDto);
        });

        return result;
    }

    public List<EnterpriseDto> getAllEnterprisesNameAndLocation(){
        List<EnterpriseDto> result = new ArrayList<>();
        TypedQuery<Enterprise> query = entityManager.createQuery("SELECT e FROM Enterprise e", Enterprise.class);
        query.getResultList().forEach(enterprise -> {
            EnterpriseDto enterpriseDto = mapToDto(enterprise);
            result.add(enterpriseDto);
        });

        return result;
    }

    private EnterpriseDto mapToDto(Enterprise enterprise){
        EnterpriseDto dto = new EnterpriseDto(enterprise);
        return dto;
    }
}
