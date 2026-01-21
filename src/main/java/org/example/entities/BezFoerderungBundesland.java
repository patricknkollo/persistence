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
public class BezFoerderungBundesland {

    @Id
    @SequenceGenerator(name = "zuDateiRolleSeq", sequenceName = "ZU_DATEIROLLE_ID_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "zuDateiRolleSeq")
    private Long bezFoerderungBundeslandSchluessel;
    private Long bezFoerderungBundeslandLaId;
    private Long bezFoerderungBundeslandWert;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BezFoerderungBundesland that = (BezFoerderungBundesland) o;
        return Objects.equals(bezFoerderungBundeslandSchluessel, that.bezFoerderungBundeslandSchluessel) && Objects.equals(bezFoerderungBundeslandLaId, that.bezFoerderungBundeslandLaId) && Objects.equals(bezFoerderungBundeslandWert, that.bezFoerderungBundeslandWert);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bezFoerderungBundeslandSchluessel, bezFoerderungBundeslandLaId, bezFoerderungBundeslandWert);
    }
}
