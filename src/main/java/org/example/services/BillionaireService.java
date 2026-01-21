package org.example.services;

import org.example.entities.Billionaire;
import org.example.repositories.BillionaireRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class BillionaireService {

    private Logger logger = LoggerFactory.getLogger(BillionaireService.class);
    @Autowired
    private BillionaireRepository repository;

    @Cacheable("person")
    public ResponseEntity<List<Billionaire>> getAllEmployeurs(){
        logger.info("this is from the database !!!");
        return new ResponseEntity<>(repository.findAll(Sort.by(Sort.Direction.DESC, "networth")), HttpStatus.OK);
    }

    public ResponseEntity<List<Billionaire>> getAllEmployeursByCountry(String country){
        logger.info("this is from the database !!!");
        List<Billionaire> persons = repository.findPersonByCountry(country);
        persons.sort(Comparator.comparing(Billionaire::getNetworth, Comparator.reverseOrder()));
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }

    public ResponseEntity<List<Billionaire>> getAllTopTenEmployeurs(){
        logger.info("this is from the database !!!");
        List<Billionaire> persons = repository.findTopTen();
        persons.sort(Comparator.comparing(Billionaire::getNetworth, Comparator.reverseOrder()));
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }

    public ResponseEntity<List<Billionaire>> getAllAfricansBillionaires(){
        logger.info("this is from the database !!!");
        List<Billionaire> persons = repository.selectAfrica();
        persons.sort(Comparator.comparing(Billionaire::getNetworth, Comparator.reverseOrder()));
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }

    public ResponseEntity<List<Billionaire>> getAllUsaBillionaires(){
        logger.info("this is from the database !!!");
        List<Billionaire> persons = repository.selectUsa();
        persons.sort(Comparator.comparing(Billionaire::getNetworth, Comparator.reverseOrder()));
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }

    public ResponseEntity<Billionaire> saveBillionaires(Billionaire billionaire){
        logger.info("this is from the database !!!");
        Billionaire person = repository.save(billionaire);
        return new ResponseEntity<>(person, HttpStatus.OK);
    }

    public ResponseEntity<Billionaire> getBillionaireById(Integer id){
        logger.info("this is from the database !!!");
        Optional <Billionaire> person = repository.selectBillionaireById(id);
        Billionaire result = person.isPresent() ? person.get() : null;
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

   /* public ResponseEntity<byte[]> getPersonReport2() throws FileNotFoundException, JRException {
        List<Person>billionaires = repository.findAll(Sort.by(Sort.Direction.ASC, "personid"));
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(billionaires);
        Map<String, Object> empParams = new HashMap<>();
        JasperPrint empReport =
                JasperFillManager.fillReport
                        (
                                JasperCompileManager.compileReport(
                                        ResourceUtils.getFile("classpath:jasperreports/billionaires.jrxml")
                                                .getAbsolutePath()) // path of the jasper report
                                , empParams // dynamic parameters
                                , dataSource
                        );
        HttpHeaders headers = new HttpHeaders();
        //set the PDF format
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", "forbes.pdf");
        //create the report in PDF format
        return new ResponseEntity<byte[]>
                (JasperExportManager.exportReportToPdf(empReport), headers, HttpStatus.OK);
    }

    public ResponseEntity<byte[]> getPersonReport() throws FileNotFoundException, JRException {
        List<PersonWithIntAge> billionairesWithIntAge = new ArrayList<>();
        List<Person>billionaires = repository.findAll(Sort.by(Sort.Direction.ASC, "personid"));
        billionaires.forEach(
                billionaire ->{
                    PersonWithIntAge personWithIntAge = new PersonWithIntAge();
                    personWithIntAge.setAge(String.valueOf(Period.between(billionaire.getAge(), LocalDate.now()).getYears()));
                    personWithIntAge.setNom(billionaire.getNom());
                    personWithIntAge.setPays(billionaire.getPays());
                    personWithIntAge.setPrenom(billionaire.getPrenom());
                    personWithIntAge.setPersonid(billionaire.getPersonid());
                    personWithIntAge.setNetworth(billionaire.getNetworth());
                    personWithIntAge.setUnite(billionaire.getUnite());

                    billionairesWithIntAge.add(personWithIntAge);
                }
        );
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(billionairesWithIntAge);
        Map<String, Object> empParams = new HashMap<>();
        JasperPrint empReport =
                JasperFillManager.fillReport
                        (
                                JasperCompileManager.compileReport(
                                        ResourceUtils.getFile("classpath:jasperreports/billionaires.jrxml")
                                                .getAbsolutePath()) // path of the jasper report
                                , empParams // dynamic parameters
                                , dataSource
                        );
        HttpHeaders headers = new HttpHeaders();
        //set the PDF format
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", "forbes.pdf");
        //create the report in PDF format
        return new ResponseEntity<byte[]>
                (JasperExportManager.exportReportToPdf(empReport), headers, HttpStatus.OK);
    }

    public ResponseEntity<byte[]> getTopTenReport() throws FileNotFoundException, JRException {
        List<PersonWithIntAge> billionairesWithIntAge = new ArrayList<>();
        List<Person>billionaires = repository.findTopTen();
        billionaires.forEach(
                billionaire ->{
                    PersonWithIntAge personWithIntAge = new PersonWithIntAge();
                    personWithIntAge.setAge(String.valueOf(Period.between(billionaire.getAge(), LocalDate.now()).getYears()));
                    personWithIntAge.setNom(billionaire.getNom());
                    personWithIntAge.setPays(billionaire.getPays());
                    personWithIntAge.setPrenom(billionaire.getPrenom());
                    personWithIntAge.setPersonid(billionaire.getPersonid());
                    personWithIntAge.setNetworth(billionaire.getNetworth());
                    personWithIntAge.setUnite(billionaire.getUnite());

                    billionairesWithIntAge.add(personWithIntAge);
                }
        );
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(billionairesWithIntAge);
        Map<String, Object> empParams = new HashMap<>();
        JasperPrint empReport =
                JasperFillManager.fillReport
                        (
                                JasperCompileManager.compileReport(
                                        ResourceUtils.getFile("classpath:jasperreports/billionaires.jrxml")
                                                .getAbsolutePath()) // path of the jasper report
                                , empParams // dynamic parameters
                                , dataSource
                        );
        HttpHeaders headers = new HttpHeaders();
        //set the PDF format
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", "forbes.pdf");
        //create the report in PDF format
        return new ResponseEntity<byte[]>
                (JasperExportManager.exportReportToPdf(empReport), headers, HttpStatus.OK);
    }

    public ResponseEntity<byte[]> getAfricansForbesReport() throws FileNotFoundException, JRException {
        List<PersonWithIntAge> billionairesWithIntAge = new ArrayList<>();
        List<Person>billionaires = repository.selectAfrica();
        billionaires.forEach(
                billionaire ->{
                    PersonWithIntAge personWithIntAge = new PersonWithIntAge();
                    personWithIntAge.setAge(String.valueOf(Period.between(billionaire.getAge(), LocalDate.now()).getYears()));
                    personWithIntAge.setNom(billionaire.getNom());
                    personWithIntAge.setPays(billionaire.getPays());
                    personWithIntAge.setPrenom(billionaire.getPrenom());
                    personWithIntAge.setPersonid(billionaire.getPersonid());
                    personWithIntAge.setNetworth(billionaire.getNetworth());
                    personWithIntAge.setUnite(billionaire.getUnite());

                    billionairesWithIntAge.add(personWithIntAge);
                }
        );
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(billionairesWithIntAge);
        Map<String, Object> empParams = new HashMap<>();
        JasperPrint empReport =
                JasperFillManager.fillReport
                        (
                                JasperCompileManager.compileReport(
                                        ResourceUtils.getFile("classpath:jasperreports/billionaires.jrxml")
                                                .getAbsolutePath()) // path of the jasper report
                                , empParams // dynamic parameters
                                , dataSource
                        );
        HttpHeaders headers = new HttpHeaders();
        //set the PDF format
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", "forbes.pdf");
        //create the report in PDF format
        return new ResponseEntity<byte[]>
                (JasperExportManager.exportReportToPdf(empReport), headers, HttpStatus.OK);
    }*/

  /*  //@Override
    public void resolveResources(ResourceLoader loader) throws IOException, JRException {
       // Map<String, Object> map = super.getParams();
        Map<String, Object> map = new HashMap<>();
        Map.of(
                        "EXECUTEMAIN_REPORT", "classpath:templates/orderpackage/orderpackageexecutemain.jrxml",
                        "HINT_REPORT", "classpath:templates/orderpackage/orderpackagehint.jrxml",
                        "KW_REPORT", "classpath:templates/orderpackage/orderpackagekw.jrxml",
                        "PART_REPORT", "classpath:templates/orderpackage/orderpackagepart.jrxml",
                        "HINT_OVERVIEW_REPORT",
                        "classpath:templates/orderpackage/orderpackagehintoverview.jrxml")
                .forEach((key, value) -> PrinterUtil.addParamFromPath(loader, key, value, map));
        try (InputStream jrxml = loader
                .getResource("classpath:templates/orderpackage/orderpackage.jrxml").getInputStream()) {
            super.setReport(JasperCompileManager.compileReport(jrxml));
        }
    }*/
}
