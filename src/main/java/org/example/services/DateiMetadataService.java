package org.example.services;

import jakarta.annotation.Nonnull;
import jakarta.transaction.Transactional;
import org.example.dto.MetaDataDto;
import org.example.dto.MetaDataInputDto;
import org.example.dto.RolleDto;
import org.example.entities.Datei;
import org.example.entities.ZuordnungDateiRolle;
import org.example.repositories.DateiDAO;
import org.example.repositories.ZuordnungDateiRolleDAO;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class DateiMetadataService {
    @NonNull
    private ZuordnungDateiRolleDAO zuordnungDateiRolleDAO;

    @Nonnull
    private DateiDAO dateiDAO;

    public DateiMetadataService(ZuordnungDateiRolleDAO rolleRepository, DateiDAO dateiRepository){
        this.zuordnungDateiRolleDAO = Objects.requireNonNull(rolleRepository, "Parameter 'rolleRepository' darf nicht null sein");
        this.dateiDAO = Objects.requireNonNull(dateiRepository, "Parameter dateiRepository darf nicht null sein");
    }

    @Transactional
    @Modifying
    public @Nonnull MetaDataDto updateDateiMetadata(MetaDataInputDto metaDataInputDto, Long id) {
        Datei datei = dateiDAO.updateDateiByIdThroughMetaData(metaDataInputDto, id);
        List<RolleDto> rolleDtos = new ArrayList<>();
        List<Long> zuordnungDateiRolleIdListVonDatei = zuordnungDateiRolleDAO
                .getZuordnungDateiRollenByDateiId(id)
                .stream()
                .map(ZuordnungDateiRolle::getRolleId)
                .toList();

        List<Long> rolleDtoIdList = metaDataInputDto.getRollen()
                .stream()
                .map(RolleDto::getId)
                .collect(Collectors.toList());

        zuordnungDateiRolleIdListVonDatei.forEach(
                rolleDtoId -> {
                    if(!rolleDtoIdList.contains(rolleDtoId)){
                        zuordnungDateiRolleDAO.deleteZuordnungDateiRolleByDateiId(id, rolleDtoId);
                    }
                }
        );
        metaDataInputDto.getRollen().forEach(
                rolle -> {
                    if(!zuordnungDateiRolleIdListVonDatei.contains(rolle.getId())) {
                        ZuordnungDateiRolle zuordnungDateiRolle = new ZuordnungDateiRolle();
                        zuordnungDateiRolle.setDateiId(id);
                        zuordnungDateiRolle.setRolleId(rolle.getId());
                        ZuordnungDateiRolle savedZuordnungDateiRolle = zuordnungDateiRolleDAO.saveZuordnungDateiRolle(zuordnungDateiRolle);
                        RolleDto rolleDto = new RolleDto();
                        rolleDto.setId(savedZuordnungDateiRolle.getRolleId());
                        rolleDtos.add(rolleDto);
                    }
                    else {
                        RolleDto rolleDto = new RolleDto();
                        rolleDto.setId(rolle.getId());
                        rolleDtos.add(rolleDto);
                    }
                }
        );
        return new MetaDataDto(rolleDtos, datei.getTechVom(), datei.getTechBis());
    }
}