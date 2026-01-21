
package tests;

import org.example.controllers.DateiMetadataController;
import org.example.dto.MetaDataDto;
import org.example.dto.MetaDataInputDto;
import org.example.dto.RolleDto;
import org.example.services.DateiMetadataService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Date;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class DateiMetadataControllerTest {

    private DateiMetadataController cut;
    @Mock
    private DateiMetadataService dateiMetadataService;

 /*   @Mock
    private AdminAccessService adminAccessService;

    @Mock
    private SpringSecurityUser principal;*/

    @Mock
    private RolleDto rolle1;

    @Mock
    private RolleDto rolle2;

    private MetaDataInputDto metaData = new MetaDataInputDto();

    private MetaDataDto metaDataDto;

    @BeforeEach
    void setUp(){
        metaDataDto = new MetaDataDto(List.of(rolle1, rolle2), new Date(2025,3,1), new Date(2025,2,2));
        cut = new DateiMetadataController(dateiMetadataService);
    }

    @Test
    void test_updateDateiMetadata(){
        Mockito.when(dateiMetadataService.updateDateiMetadata(metaData, 7L)).thenReturn(metaDataDto);
        ResponseEntity<MetaDataDto> res = cut.updateDateiById(metaData, 7L);
        Assertions.assertEquals(new ResponseEntity<>(metaDataDto, HttpStatus.OK), res);

    }
}
