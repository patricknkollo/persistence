package org.example.services;

import org.example.entities.Personne;
import org.example.repositories.PersonneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PersonneService {

    private PersonneRepository repository;

    public PersonneService(PersonneRepository personRepository){
        this.repository = personRepository;
    }

    @Transactional(readOnly = true)
    public List<Personne>getAllPersons(){
        return repository.getPersonsListeSortiert();
    }

    @Transactional(readOnly = true)
    public List<Personne>getAllPersonsWithName(String name){
        return repository.getPersonByName(name);
    }

    @Transactional(readOnly = true)
    public Personne getPersonByid(Integer id){
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Personne getPersonByid2(Integer id){
        return repository.findById2(id);
    }
    @Transactional
    public ResponseEntity<Personne> updatePerson(Integer id, Personne person){
        return new ResponseEntity<>(repository.updatePersonById(id,person), HttpStatus.OK);
    }
    @Transactional
    public ResponseEntity<Personne> savePerson(Personne person){
        return new ResponseEntity<>(repository.savePerson(person), HttpStatus.OK);
    }
    @Transactional
    public void deletePerson(Integer id){
        repository.deletePersonById(id);
    }
}
