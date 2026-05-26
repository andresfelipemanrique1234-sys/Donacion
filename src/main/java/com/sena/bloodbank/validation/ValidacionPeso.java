package com.sena.bloodbank.validation;

import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.exception.DonanteNoAptoException;
import org.springframework.stereotype.Component;

@Component
public class ValidacionPeso implements ValidacionDonante {

    private static final double PESO_MINIMO = 50.0;

    @Override
    public void validar(Donante donante) {
        if (donante.getPeso() < PESO_MINIMO) {
            throw new DonanteNoAptoException(
                String.format("El donante debe pesar mínimo %.0fkg. Peso actual: %.1fkg", PESO_MINIMO, donante.getPeso())
            );
        }
    }
}