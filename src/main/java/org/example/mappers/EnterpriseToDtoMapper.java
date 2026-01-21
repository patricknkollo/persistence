package org.example.mappers;

import lombok.NoArgsConstructor;
import org.example.dto.EnterpriseDto;
import org.example.entities.Enterprise;

@NoArgsConstructor
public class EnterpriseToDtoMapper {

    public static EnterpriseDto mapToModel(Enterprise enterprise){
        return new EnterpriseDto(enterprise);
    }
}
