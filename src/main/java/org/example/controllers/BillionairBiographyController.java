package org.example.controllers;


import org.example.entities.Biography;
import org.example.services.BillionaireBiographyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@CrossOrigin(origins = "*")
public class BillionairBiographyController {

    @Autowired
    private BillionaireBiographyService service;

    @RequestMapping(path = "/api/biography", method = RequestMethod.GET)
    public @ResponseBody  ResponseEntity<Biography> findBillionaireBiography(@RequestParam("id") Integer biographyid ){
        return service.getBillionaireHistoryByBiographyID(biographyid);
    }

    @RequestMapping(path = "/api/biography/billionaire", method = RequestMethod.GET)
    public @ResponseBody  ResponseEntity<Biography> findBillionaireBiographyByBillid(@RequestParam("id") Integer billionaireid ){
        return service.getBillionaireHistoryByBiographyID(billionaireid);
    }
}