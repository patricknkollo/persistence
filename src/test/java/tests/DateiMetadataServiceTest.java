
package tests;

import org.example.dto.MetaDataDto;
import org.example.dto.MetaDataInputDto;
import org.example.dto.RolleDto;
import org.example.entities.Datei;
import org.example.entities.ZuordnungDateiRolle;
import org.example.repositories.DateiDAO;
import org.example.repositories.ZuordnungDateiRolleDAO;
import org.example.services.DateiMetadataService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class DateiMetadataServiceTest {

    private DateiMetadataService cut;

    @Mock
    private ZuordnungDateiRolleDAO zuordnungDateiRolleDAO;

    @Mock
    private DateiDAO dateiDAO;

    @Mock
    private RolleDto rolle1;

    @Mock
    private RolleDto rolle2;

    @Mock
    private ZuordnungDateiRolle zuordnungDateiRolle1;

    private MetaDataDto metaDataDto;

    private MetaDataInputDto metaDataInputDto = new MetaDataInputDto();

    private List<RolleDto> rolleDtos = new ArrayList<>();

    private Datei datei;

    @BeforeEach
    void setUp(){
      rolleDtos = List.of(rolle1, rolle2);
      metaDataInputDto = new MetaDataInputDto();
      metaDataInputDto.setRollen(rolleDtos);
      metaDataInputDto.setTechGueltigVon(new Date(2025,3,1));
      metaDataInputDto.setTechGueltigVon(new Date(2025,2,2));
      cut = new DateiMetadataService(zuordnungDateiRolleDAO, dateiDAO);
      datei = new Datei();
      metaDataDto = new MetaDataDto(rolleDtos, new Date(2025,1,1), new Date(2025,2,2));
      datei.setTechBis(metaDataInputDto.getTechGueltigBis());
      datei.setTechVom(metaDataInputDto.getTechGueltigVon());
    }

    @Test
    void test_updateDateiMetadata(){
        Mockito.when(dateiDAO.updateDateiByIdThroughMetaData(metaDataInputDto, 7L)).thenReturn(datei);
        Mockito.when(zuordnungDateiRolleDAO.getZuordnungDateiRollenByDateiId(7L)).thenReturn(List.of(zuordnungDateiRolle1));
        Mockito.when(rolle1.getId()).thenReturn(11L);
        Mockito.when(rolle2.getId()).thenReturn(22L);
        Mockito.when(zuordnungDateiRolleDAO.saveZuordnungDateiRolle(ArgumentMatchers.isA(ZuordnungDateiRolle.class))).thenReturn(zuordnungDateiRolle1);
        Mockito.when(zuordnungDateiRolle1.getRolleId()).thenReturn(25L);
        MetaDataDto res = cut.updateDateiMetadata(metaDataInputDto, 7L);
        Assertions.assertEquals(25L,res.getRollen().get(0).getId());
        Mockito.verify(zuordnungDateiRolleDAO, Mockito.times(2)).saveZuordnungDateiRolle(ArgumentMatchers.isA(ZuordnungDateiRolle.class));
        Mockito.verify(zuordnungDateiRolleDAO, Mockito.times(1)).deleteZuordnungDateiRolleByDateiId(ArgumentMatchers.isA(Long.class), ArgumentMatchers.isA(Long.class));
    }
}

