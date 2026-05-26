package com.sena.bloodbank.service;

import com.sena.bloodbank.dto.DonacionRequest;
import com.sena.bloodbank.dto.DonacionResponse;

import java.util.List;

public interface DonacionService {
    
    DonacionResponse registrarDonacion(DonacionRequest request);
    
    List<DonacionResponse> listarDonaciones();
    
    DonacionResponse obtenerDonacionPorId(Long id);
    
    List<DonacionResponse> obtenerHistorialPorDonante(Long donanteId);
}