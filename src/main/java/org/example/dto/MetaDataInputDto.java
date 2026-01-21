package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.annotation.Nonnull;
import org.example.validators.ValidDateRange;

import java.util.Date;
import java.util.List;
import java.util.Objects;

@JsonPropertyOrder({ "rollen", "technisch-gueltig-von", "technisch-gueltig-bis" })
@ValidDateRange
public class MetaDataInputDto {

    @JsonProperty( value = "rollen")
    @Nonnull
    private List<RolleDto> rollen;

    @JsonProperty( value = "technisch-gueltig-von")
    @Nonnull
    private Date techGueltigVon;

    @JsonProperty( value = "technisch-gueltig-bis")
    @Nonnull
    private Date techGueltigBis;


    public List<RolleDto> getRollen() {
        return rollen == null ? null : List.copyOf(rollen);
    }

    public void setRollen(List<RolleDto> rollen) {
        this.rollen = rollen == null ? null : List.copyOf(rollen);
    }

    public Date getTechGueltigVon() {
        return techGueltigVon == null ? null : (Date) techGueltigVon.clone();
    }

    public void setTechGueltigVon(Date techGueltigVon) {
        this.techGueltigVon = techGueltigVon == null ? null : (Date) techGueltigVon.clone();
    }

    public Date getTechGueltigBis() {
        return techGueltigBis == null ? null : (Date) techGueltigBis.clone();
    }

    public void setTechGueltigBis(Date techGueltigBis) {
        this.techGueltigBis = techGueltigBis == null ? null : (Date) techGueltigBis.clone();
    }
    @Override
    public boolean equals(Object o) {
        if (this == o){ return true;}
        if (o == null || getClass() != o.getClass()){ return false;}
        MetaDataInputDto that = (MetaDataInputDto) o;
        return Objects.equals(rollen, that.rollen) && Objects.equals(techGueltigVon, that.techGueltigVon) && Objects.equals(techGueltigBis, that.techGueltigBis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollen, techGueltigVon, techGueltigBis);
    }
}
