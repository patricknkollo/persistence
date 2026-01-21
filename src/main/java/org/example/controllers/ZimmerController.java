package org.example.controllers;

import org.example.entities.Zimmer;
import org.example.services.ZimmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/api/zimmer")
@CrossOrigin("*")
public class ZimmerController {

    @Autowired
    private ZimmerService service;
    @RequestMapping(path = "/all", method = RequestMethod.GET)
    public @ResponseBody ResponseEntity<List<Zimmer>> allZimmers(){
        return service.getAllZimmers();
    }
    @RequestMapping(path = "/save", method = RequestMethod.POST)
    public @ResponseBody ResponseEntity<Zimmer> saveZimmer(@RequestBody Zimmer zimmer){
        return service.saveZimmer(zimmer);
    }
    @RequestMapping(path = "/nummer", method = RequestMethod.GET)
    public @ResponseBody ResponseEntity<Zimmer> getZimmerWithNummer(@RequestParam("number") String nummer){
        return service.getZimmerWithNummer(nummer);
    }
}
