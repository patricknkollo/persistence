package org.example.controllers;

import org.example.entities.Person;
import org.example.services.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/person")
public class PersonController {

    private PersonService service;
    public PersonController(PersonService personService){
        this.service = personService;
    }

    @RequestMapping(path = "/all", method = RequestMethod.GET)
    public @ResponseBody List<Person> AllPersonsFromDatabase(){
        return service.getAllPersons();
    }

    @RequestMapping(path = "/name/{name}", method = RequestMethod.GET)
    public @ResponseBody List<Person> AllPersonsFromDatabaseByName(@RequestParam("name") String nom){
        return service.getAllPersonsWithName(nom);
    }

    @RequestMapping(path = "/id/{thisid}", method = RequestMethod.GET)
    public @ResponseBody Person findPersonWithId(@PathVariable("thisid") Integer id){
        return service.getPersonByid(id);
    }
}
