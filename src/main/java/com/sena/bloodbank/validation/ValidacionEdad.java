package com.sena.bloodbank.validation;

import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.exception.DonanteNoAptoException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;

@Component
public class ValidacionEdad implements ValidacionDonante {

    private static final int EDAD_MINIMA = 18;

    @Override
    public void validar(Donante donante) {
        int edad = Period.between(donante.getFechaNacimiento(), LocalDate.now()).getYears();
        if (edad < EDAD_MINIMA) {
            throw new DonanteNoAptoException(
                String.format("El donante debe ser mayor de %d años. Edad actual: %d", EDAD_MINIMA, edad)
            );
        }
    }
}