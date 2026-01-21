package org.example.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.example.entities.Enterprise;

@JsonPropertyOrder({"name", "location"})
public class EnterpriseDto {
    private Enterprise enterprise;
    public EnterpriseDto(Enterprise enterprise){
        this.enterprise=enterprise;
    }

    public String getName(){
        return enterprise.getName();
    }

    public String getLocation(){
        return enterprise.getLocation();
    }
}
