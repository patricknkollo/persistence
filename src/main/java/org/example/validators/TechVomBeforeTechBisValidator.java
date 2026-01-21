package org.example.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.dto.MetaDataInputDto;

public class TechVomBeforeTechBisValidator implements ConstraintValidator<ValidDateRange, MetaDataInputDto> {
    @Override
    public boolean isValid(MetaDataInputDto metaDataInputDto, ConstraintValidatorContext context) {
        if (metaDataInputDto.getTechGueltigVon() == null || metaDataInputDto.getTechGueltigBis() == null){
            return true;
        }
        if(!metaDataInputDto.getTechGueltigVon().before(metaDataInputDto.getTechGueltigBis())){
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("technisch-gueltig-von darf nicht nach technisch-gueltig-bis liegen")
                    .addPropertyNode("Problem")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }

    @Override
    public void initialize(ValidDateRange constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }
}
