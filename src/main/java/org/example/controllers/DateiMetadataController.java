package org.example.controllers;


import jakarta.validation.Valid;
import jakarta.validation.constraints.PositiveOrZero;
import org.example.dto.MetaDataDto;
import org.example.dto.MetaDataInputDto;
import org.example.services.DateiMetadataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@Controller
@RequestMapping(path = "/pd/admin/dateien" )
public class DateiMetadataController {

    @NonNull
    private DateiMetadataService dateiMetadataService;

    //@NonNull
    //private AdminAccessService adminAccessService;

    public DateiMetadataController(DateiMetadataService dateiMetadataService
                  //                 ,AdminAccessService adminAccessService
    ){
        this.dateiMetadataService = Objects.requireNonNull(dateiMetadataService,
                "Der Parameter 'dateiMetadataService' darf nicht null sein");
       /* this.adminAccessService = Objects.requireNonNull(adminAccessService,
                "Der Parameter 'adminAccessService' darf nicht null sein");*/
    }

    @PutMapping(path = "/{ID}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<MetaDataDto> updateDateiById(@Valid @RequestBody MetaDataInputDto metaData, @PositiveOrZero @PathVariable("ID") Long id
                                                       //, SpringSecurityUser principal
    ){
       // adminAccessService.assertAllowedAdmin(principal);
        return new ResponseEntity<>(dateiMetadataService.updateDateiMetadata(metaData, id), HttpStatus.OK);
    }
}
