package com.sena.bloodbank.validation;

import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.exception.ConsentimientoNoFirmadoException;
import org.springframework.stereotype.Component;

@Component
public class ValidacionConsentimiento implements ValidacionDonante {

    @Override
    public void validar(Donante donante) {
        if (donante.getConsentimiento() == null) {
            throw new ConsentimientoNoFirmadoException("El donante no tiene consentimiento registrado");
        }
        
        if (!Boolean.TRUE.equals(donante.getConsentimiento().getAceptaConsentimiento())) {
            throw new ConsentimientoNoFirmadoException("El donante no ha aceptado el consentimiento informado");
        }
        
        String firma = donante.getConsentimiento().getFirmaConsentimiento();
        if (firma == null || firma.trim().isEmpty()) {
            throw new ConsentimientoNoFirmadoException("El donante no tiene firma de consentimiento registrada");
        }
    }
}