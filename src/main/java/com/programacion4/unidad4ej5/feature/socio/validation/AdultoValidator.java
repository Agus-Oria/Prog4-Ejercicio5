package com.programacion4.unidad4ej5.feature.socio.validation;

import java.time.LocalDate;
import java.time.Period;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AdultoValidator implements ConstraintValidator<Adulto, LocalDate> {

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        if (value == null) return true;

        return Period.between(value, LocalDate.now()).getYears() >= 18;
    }
}
