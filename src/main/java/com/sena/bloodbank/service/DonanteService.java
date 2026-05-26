package com.sena.bloodbank.service;

import com.sena.bloodbank.dto.DonanteRequest;
import com.sena.bloodbank.dto.DonanteResponse;

import java.util.List;

public interface DonanteService {
    
    DonanteResponse registrarDonante(DonanteRequest request);
    
    List<DonanteResponse> listarDonantes();
    
    DonanteResponse obtenerDonantePorId(Long id);
    
    DonanteResponse actualizarDonante(Long id, DonanteRequest request);
    
    void eliminarDonante(Long id);
}