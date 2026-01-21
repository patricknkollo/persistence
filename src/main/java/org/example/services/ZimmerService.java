package org.example.services;

import org.example.entities.Zimmer;
import org.example.repositories.ZimmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZimmerService {

    @Autowired
    private ZimmerRepository repository;

    public ResponseEntity<List<Zimmer>> getAllZimmers(){
        return new ResponseEntity<>(repository.getAllZimmer(), HttpStatus.OK);
    }
    public ResponseEntity<Zimmer> getZimmerWithNummer(String nummer){
        return new ResponseEntity<>(repository.getZimmerWithZimmerNummer(nummer), HttpStatus.OK);
    }
    public ResponseEntity<Zimmer> saveZimmer(Zimmer zimmer){
        return new ResponseEntity<>(repository.saveAZimmer(zimmer), HttpStatus.OK);
    }
}
