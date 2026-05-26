package com.sena.bloodbank.service;

import com.sena.bloodbank.dto.ConsentimientoRequest;
import com.sena.bloodbank.dto.ConsentimientoResponse;

public interface ConsentimientoService {
    
    ConsentimientoResponse registrarConsentimiento(ConsentimientoRequest request);
    
    ConsentimientoResponse obtenerConsentimientoPorDonante(Long donanteId);
}