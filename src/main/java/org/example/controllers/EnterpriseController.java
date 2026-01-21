package org.example.controllers;

import org.example.dto.EnterpriseDto;
import org.example.entities.Enterprise;
import org.example.mappers.EnterpriseToDtoMapper;
import org.example.services.EnterpriseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/enterprise")
@CrossOrigin("*")
public class EnterpriseController {

    private EnterpriseService service;

    public EnterpriseController(EnterpriseService enterpriseService){
        this.service=enterpriseService;
    }

    @RequestMapping(path = "/all", method = RequestMethod.GET)
    public @ResponseBody List<Enterprise> allEnterprises(){
        return service.getAllEnterprises();
    }

    /**
     * ici je fais une autre sorte de projection. Differente des type de projection  que j'avais fais jusqu'ici
     * @return EnterpriseDto List
     */
    @RequestMapping(path = "/all/dto", method = RequestMethod.GET)
    @ResponseBody
    public List<EnterpriseDto> allEnterprisesAsDto(){
        return service.getAllEnterprises().stream().map(EnterpriseToDtoMapper::mapToModel).toList();
    }
}
