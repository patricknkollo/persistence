package org.example.controllers;

import org.example.entities.Personne;
import org.example.services.PersonneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/personne")
@CrossOrigin("*")
public class PersonneController {

    private PersonneService service;
    public PersonneController(PersonneService personService){
        this.service = personService;
    }

    @RequestMapping(path = "/all", method = RequestMethod.GET)
    public @ResponseBody List<Personne> AllPersonsFromDatabase(){
        return service.getAllPersons();
    }

    @RequestMapping(path = "/name/{name}", method = RequestMethod.GET)
    public @ResponseBody List<Personne> AllPersonsFromDatabaseByName(@RequestParam("name") String nom){
        return service.getAllPersonsWithName(nom);
    }

    @RequestMapping(path = "/id/{thisid}", method = RequestMethod.GET)
    public @ResponseBody Personne findPersonWithId(@PathVariable("thisid") Integer id){
        return service.getPersonByid(id);
    }

    @RequestMapping(path = "/id2/{thisid}", method = RequestMethod.GET)
    public @ResponseBody Personne findPersonWithId2(@PathVariable("thisid") Integer id){
        return service.getPersonByid2(id);
    }

    @RequestMapping(path = "/update/{thisid}", method = RequestMethod.PUT)
    public @ResponseBody ResponseEntity<Personne> updatePersonWithId2(@PathVariable("thisid") Integer id, @RequestBody Personne person){
        return service.updatePerson(id, person);
    }

    @RequestMapping(path = "/save", method = RequestMethod.POST)
    public @ResponseBody ResponseEntity<Personne> savePersonWith(@RequestBody Personne person){
        return service.savePerson( person);
    }

    @RequestMapping(path = "/delete/{thisid}", method = RequestMethod.DELETE)
    public void deletePersonWithId2(@PathVariable("thisid") Integer id){
        service.deletePerson(id);
    }
}
