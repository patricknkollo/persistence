package org.example.controllers;

import org.example.entities.Billionaire;
import org.example.services.BillionaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/api/billionaire" , produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin("*")
public class BillionaireController {

    @Autowired
    private BillionaireService service;

    @RequestMapping(path = "/all", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<List<Billionaire>> getAllEmployeurs(){
        return service.getAllEmployeurs();
    }

    @RequestMapping(path = "/all/{country}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<List<Billionaire>> getAllEmployeursByCountry(@PathVariable("country") String pays){
        return service.getAllEmployeursByCountry(pays);
    }

    @RequestMapping(path = "/topten", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<List<Billionaire>> getAllTopTenBillionaires(){
        return service.getAllTopTenEmployeurs();
    }

    @RequestMapping(path = "/africans", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<List<Billionaire>> getAllAfricansEmployeurs(){
        return service.getAllAfricansBillionaires();
    }

    @RequestMapping(path = "/usa", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<List<Billionaire>> getAllUsaBillionaires(){
        return service.getAllUsaBillionaires();
    }

    @RequestMapping(path = "/post", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Billionaire> saveBillionaire(@RequestBody Billionaire billionaire){
        return service.saveBillionaires(billionaire);
    }

    @RequestMapping(path = "/detail/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Billionaire> getBillionaireById(@PathVariable("id") Integer id){
        return service.getBillionaireById(id);
    }

   /* @RequestMapping(path = "/all/report", method = RequestMethod.GET, produces = MediaType.APPLICATION_PDF_VALUE)
    @ResponseBody
    public ResponseEntity<byte[]> getAllFrobesReport() throws JRException, FileNotFoundException {
        return service.getPersonReport();
    }

    @RequestMapping(path = "/africans/report", method = RequestMethod.GET, produces = MediaType.APPLICATION_PDF_VALUE)
    @ResponseBody
    public ResponseEntity<byte[]> getAfricansFrobesReport() throws JRException, FileNotFoundException {
        return service.getAfricansForbesReport();
    }

    @RequestMapping(path = "/topten/report", method = RequestMethod.GET, produces = MediaType.APPLICATION_PDF_VALUE)
    @ResponseBody
    public ResponseEntity<byte[]> getTopTenFrobesReport() throws JRException, FileNotFoundException {
        return service.getTopTenReport();
    }*/
}