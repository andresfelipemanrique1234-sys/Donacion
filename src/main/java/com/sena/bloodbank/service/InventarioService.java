package com.sena.bloodbank.service;

import com.sena.bloodbank.enums.TipoSangre;
import com.sena.bloodbank.dto.InventarioResponse;

import java.util.List;

public interface InventarioService {
    
    List<InventarioResponse> consultarInventario();
    
    InventarioResponse consultarPorTipoSangre(TipoSangre tipoSangre);
}