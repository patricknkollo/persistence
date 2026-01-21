package org.example.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = NetworthValidator.class)
public @interface IsAPositivNumber {

    String message() default "the networth muss be a number!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
