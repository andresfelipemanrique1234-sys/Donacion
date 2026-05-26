package com.sena.bloodbank.validation;

import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.exception.DonanteNoAptoException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;

@Component
public class ValidacionTiempoDonacion implements ValidacionDonante {

    private static final int MESES_MINIMOS = 3;

    @Override
    public void validar(Donante donante) {
        if (donante.getFechaUltimaDonacion() != null) {
            Period periodo = Period.between(donante.getFechaUltimaDonacion(), LocalDate.now());
            int mesesTotales = periodo.getYears() * 12 + periodo.getMonths();
            
            if (mesesTotales < MESES_MINIMOS) {
                throw new DonanteNoAptoException(
                    String.format("Deben pasar mínimo %d meses desde la última donación. Última donación: %s",
                        MESES_MINIMOS, donante.getFechaUltimaDonacion())
                );
            }
        }
    }
}