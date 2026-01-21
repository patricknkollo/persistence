package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.springframework.hateoas.RepresentationModel;

import java.util.Date;
import java.util.List;
import java.util.Objects;

@JsonPropertyOrder({ "rollen", "technisch-gueltig-von", "technisch-gueltig-bis" })
public class MetaDataDto extends RepresentationModel<MetaDataDto> {
    private List<RolleDto> rollen;
    private Date technischGueltigVon;
    private Date technischGueltigBis;

    public MetaDataDto(List<RolleDto> rollen, Date technischGueltigVon, Date technischGueltigBis){
        this.rollen = rollen;
        this.technischGueltigVon = technischGueltigVon;
        this.technischGueltigBis = technischGueltigBis;
    }

    @JsonProperty(value = "rollen")
    public List<RolleDto> getRollen() {
        return rollen == null ? null : List.copyOf(rollen);
    }

    @JsonProperty( value = "technisch-gueltig-von")
    public Date getTechnischGueltigVon() {
        return technischGueltigVon == null ? null : (Date) technischGueltigVon.clone();
    }

    @JsonProperty(value = "technisch-gueltig-bis")
    public Date getTechnischGueltigBis() {
        return technischGueltigBis == null ? null : (Date) technischGueltigBis.clone();
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MetaDataDto that)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        return getRollen().equals(that.getRollen())
                && getTechnischGueltigVon().equals(that.getTechnischGueltigVon())
                && getTechnischGueltigBis().equals(that.getTechnischGueltigBis());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getRollen(), getTechnischGueltigVon(), getTechnischGueltigBis());
    }
}
