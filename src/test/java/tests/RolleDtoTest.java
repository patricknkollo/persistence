
package tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.dto.RolleDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RolleDtoTest {
    private RolleDto cut;

    @BeforeEach
    void setUp(){
        cut = new RolleDto();
    }

    @Test
    void testId()  {
        assertThat(cut.getId()).isNull();
        cut.setId(123L);
        assertThat(cut.getId()).isEqualTo(123L);
        cut.setId(null);
        assertThat(cut.getId()).isNull();
    }
}

