package org.example.services;

import org.example.entities.Enterprise;
import org.example.repositories.EnterpriseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnterpriseService {

    private EnterpriseRepository repository;

    public EnterpriseService(EnterpriseRepository enterpriseRepository){
        this.repository=enterpriseRepository;
    }

    public List<Enterprise>getAllEnterprises(){
        return repository.getAllEnterprises();
    }
}
