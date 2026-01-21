
package tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.dto.MetaDataInputDto;
import org.example.dto.RolleDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class MetaDataInputDtoTest {

    private MetaDataInputDto cut;

    private RolleDto rolle;

    @BeforeEach
    void setUp() {
        cut = new MetaDataInputDto();
        rolle = new RolleDto();
    }

    @Test
    void test_getTechGueltigBis() {
        assertThat(cut.getTechGueltigBis()).isNull();
        cut.setTechGueltigBis(new Date(2025,3,1));
        assertThat(cut.getTechGueltigBis()).isEqualTo(new Date(2025,3,1));
        cut.setTechGueltigBis(null);
        assertThat(cut.getTechGueltigBis()).isNull();
    }

    @Test
    void test_getTechGueltigVon() {
        assertThat(cut.getTechGueltigVon()).isNull();
        cut.setTechGueltigVon(new Date(2025,3,1));
        assertThat(cut.getTechGueltigVon()).isEqualTo(new Date(2025,3,1));
        cut.setTechGueltigVon(null);
        assertThat(cut.getTechGueltigVon()).isNull();
    }

    @Test
    void test_getRollen() {
        assertThat(cut.getRollen()).isNull();
        cut.setRollen(List.of(rolle));
        assertThat(cut.getRollen().size()).isEqualTo(1);
        assertThat(cut.getRollen()).contains(rolle);
        cut.setRollen(null);
        assertThat(cut.getRollen()).isNull();
    }

    @Test
    void test_equal_normal_case() {
    MetaDataInputDto compared = new MetaDataInputDto();
    cut.setTechGueltigVon(new Date(2025,3,1));
    cut.setTechGueltigBis(new Date(2025,3,10));
    cut.setRollen(List.of(rolle));
    compared.setTechGueltigVon(new Date(2025,3,1));
    compared.setTechGueltigBis(new Date(2025,3,10));
    compared.setRollen(List.of(rolle));
    Assertions.assertTrue(cut.equals(compared));
    }

    @Test
    void test_equal_o_case() {
        Object compared = new MetaDataInputDto();
        Assertions.assertTrue(cut.equals(compared));
    }

    @Test
    void test_equal_Null_case() {
        Assertions.assertFalse(cut.equals(null));
    }

    @Test
    void test_HashCode() {
        cut.setTechGueltigVon(new Date(2025,3,1));
        cut.setTechGueltigBis(new Date(2025,3,10));
        cut.setRollen(List.of(rolle));
        Assertions.assertEquals(Objects.hash(List.of(rolle), new Date(2025,3,1), new Date(2025,3,10)), cut.hashCode());
    }
}

