package org.example.services;

import org.example.entities.Person;
import org.example.repositories.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PersonService {

    private PersonRepository repository;

    public PersonService(PersonRepository personRepository){
        this.repository = personRepository;
    }

    @Transactional(readOnly = true)
    public List<Person>getAllPersons(){
        return repository.getPersonsListeSortiert();
    }

    @Transactional(readOnly = true)
    public List<Person>getAllPersonsWithName(String name){
        return repository.getPersonByName(name);
    }

    @Transactional(readOnly = true)
    public Person getPersonByid(Integer id){
        return repository.findById(id);
    }
}
