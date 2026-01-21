

package tests;

import org.example.dto.MetaDataDto;
import org.example.dto.RolleDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class MetaDataDtoTest {

    private MetaDataDto cut;
    private RolleDto rolle;
    private List<RolleDto> rollen;
    private Date technischGueltigVon;
    private Date technischGueltigBis;

    @BeforeEach
    void setUpNull() {
        cut = new MetaDataDto(rollen, technischGueltigVon, technischGueltigBis);
    }
    void setUp() {
        rolle = new RolleDto();
        rolle.setId(3L);
        rollen = List.of(rolle);
        technischGueltigVon = new Date(2025,3,1);
        technischGueltigBis = new Date(2025,3,1);
        cut = new MetaDataDto(rollen, technischGueltigVon, technischGueltigBis);
    }

    void setRollenNull(){
        technischGueltigVon = new Date(2025,3,1);
        technischGueltigBis = new Date(2025,3,1);
        cut = new MetaDataDto(null, technischGueltigVon, technischGueltigBis);
    }

    void setTechnischGueltigVonNull(){
        rolle = new RolleDto();
        rolle.setId(3L);
        rollen = List.of(rolle);
        technischGueltigVon = new Date(2025,3,1);
        cut = new MetaDataDto(rollen, null, technischGueltigBis);
    }
    void setTechnischGueltigBisNull(){
        rolle = new RolleDto();
        rolle.setId(3L);
        rollen = List.of(rolle);
        technischGueltigBis = new Date(2025,3,1);
        cut = new MetaDataDto(rollen, technischGueltigVon, null);
    }

    @Test
    void test_getTechGueltigBis() {
        assertThat(cut.getTechnischGueltigBis()).isNull();
        setUp();
        assertThat(cut.getTechnischGueltigBis()).isEqualTo(new Date(2025,3,1));
        setTechnischGueltigBisNull();
        assertThat(cut.getTechnischGueltigBis()).isNull();
    }

    @Test
    void test_getTechGueltigVon() {
        assertThat(cut.getTechnischGueltigVon()).isNull();
        setUp();
        assertThat(cut.getTechnischGueltigVon()).isEqualTo(new Date(2025,3,1));
        setTechnischGueltigVonNull();
        assertThat(cut.getTechnischGueltigVon()).isNull();
    }

    @Test
    void test_getRollen() {
        assertThat(cut.getRollen()).isNull();
        setUp();
        assertThat(cut.getRollen().size()).isEqualTo(1);
        assertThat(cut.getRollen()).contains(rolle);
        setRollenNull();
        assertThat(cut.getRollen()).isNull();
    }

    @Test
    void test_equals_normal_case() {
        setUp();
        MetaDataDto compared = new MetaDataDto(rollen, technischGueltigVon, technischGueltigBis);
        Assertions.assertTrue(cut.equals(compared));
    }

    @Test
    void test_equals_o_case() {
        setUp();
        Object o = new MetaDataDto(rollen, technischGueltigVon, technischGueltigBis);
        Assertions.assertTrue(cut.equals(o));
    }

    @Test
    void test_equals_Not_instanceOf_case() {
        setUp();
        Object o = new StringBuilder("object");
        Assertions.assertFalse(cut.equals(o));
    }

    @Test
    void test_HashCode() {
        setUp();
        Assertions.assertNotEquals(Objects.hash(super.hashCode(), rollen, technischGueltigVon, technischGueltigBis), cut.hashCode());
    }
}

