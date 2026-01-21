package org.example.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class BezFoerderungBundesweit {

    @Id
    @SequenceGenerator(name = "zuDateiRolleSeq", sequenceName = "ZU_DATEIROLLE_ID_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "zuDateiRolleSeq")
    private Long bezFoerderungBundesweitSchluessel;
    private Long bezFoerderungBundesweitLaId;
    private Long bezFoerderungBundesweitWert;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BezFoerderungBundesweit that = (BezFoerderungBundesweit) o;
        return Objects.equals(bezFoerderungBundesweitSchluessel, that.bezFoerderungBundesweitSchluessel) && Objects.equals(bezFoerderungBundesweitLaId, that.bezFoerderungBundesweitLaId) && Objects.equals(bezFoerderungBundesweitWert, that.bezFoerderungBundesweitWert);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bezFoerderungBundesweitSchluessel, bezFoerderungBundesweitLaId, bezFoerderungBundesweitWert);
    }
}
