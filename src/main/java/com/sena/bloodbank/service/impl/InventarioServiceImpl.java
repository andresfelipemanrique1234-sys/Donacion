package com.sena.bloodbank.service.impl;

import com.sena.bloodbank.domain.Inventario;
import com.sena.bloodbank.enums.TipoSangre;
import com.sena.bloodbank.dto.InventarioResponse;
import com.sena.bloodbank.exception.ResourceNotFoundException;
import com.sena.bloodbank.mapper.InventarioMapper;
import com.sena.bloodbank.repository.InventarioRepository;
import com.sena.bloodbank.service.InventarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventarioServiceImpl implements InventarioService {

    private final InventarioRepository inventarioRepository;
    private final InventarioMapper inventarioMapper;

    @Override
    public List<InventarioResponse> consultarInventario() {
        log.debug("Consultando inventario completo");
        inicializarInventarioSiEsNecesario();
        
        return inventarioRepository.findAll()
                .stream()
                .map(inventarioMapper::toResponse)
                .toList();
    }

    @Override
    public InventarioResponse consultarPorTipoSangre(TipoSangre tipoSangre) {
        log.debug("Consultando inventario para tipo de sangre: {}", tipoSangre.getValor());
        
        Inventario inventario = inventarioRepository.findByTipoSangre(tipoSangre)
                .orElseGet(() -> {
                    Inventario nuevo = Inventario.builder()
                            .tipoSangre(tipoSangre)
                            .cantidadTotalMl(0)
                            .unidadesDisponibles(0)
                            .build();
                    return inventarioRepository.save(nuevo);
                });
        
        return inventarioMapper.toResponse(inventario);
    }

    private void inicializarInventarioSiEsNecesario() {
        long count = inventarioRepository.count();
        if (count < TipoSangre.values().length) {
            log.info("Inicializando inventario con tipos de sangre faltantes");
            Arrays.stream(TipoSangre.values()).forEach(tipo -> {
                if (!inventarioRepository.existsByTipoSangre(tipo)) {
                    inventarioRepository.save(Inventario.builder()
                            .tipoSangre(tipo)
                            .cantidadTotalMl(0)
                            .unidadesDisponibles(0)
                            .build());
                }
            });
        }
    }
}