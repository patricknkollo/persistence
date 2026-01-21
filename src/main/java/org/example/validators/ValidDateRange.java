package org.example.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = TechVomBeforeTechBisValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDateRange {
    String message() default "Das Datum technisch-gueltig-vom darf nicht nach dem datum technisch-gueltig-vom liegen";
    Class<?>[] groups() default {};
    Class<? extends Payload> [] payload() default {};
}
