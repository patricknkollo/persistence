package org.example.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NetworthValidator implements ConstraintValidator<IsAPositivNumber, Integer> {

    @Override
    public void initialize(IsAPositivNumber networth) {
    }

    @Override
    public boolean isValid(Integer networthField, ConstraintValidatorContext constraintValidatorContext) {
        return networthField >= 0;
    }
}
