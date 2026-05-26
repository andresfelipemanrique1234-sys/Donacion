package com.sena.bloodbank.service.impl;

import com.sena.bloodbank.domain.Consentimiento;
import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.dto.ConsentimientoRequest;
import com.sena.bloodbank.dto.ConsentimientoResponse;
import com.sena.bloodbank.exception.ConsentimientoNoFirmadoException;
import com.sena.bloodbank.exception.ResourceNotFoundException;
import com.sena.bloodbank.mapper.ConsentimientoMapper;
import com.sena.bloodbank.repository.ConsentimientoRepository;
import com.sena.bloodbank.repository.DonanteRepository;
import com.sena.bloodbank.service.ConsentimientoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ConsentimientoServiceImpl implements ConsentimientoService {

    private final ConsentimientoRepository consentimientoRepository;
    private final DonanteRepository donanteRepository;
    private final ConsentimientoMapper consentimientoMapper;

    @Override
    public ConsentimientoResponse registrarConsentimiento(ConsentimientoRequest request) {
        log.info("Registrando consentimiento para donante ID: {}", request.getDonanteId());
        
        Donante donante = donanteRepository.findById(request.getDonanteId())
                .orElseThrow(() -> new ResourceNotFoundException("Donante no encontrado con ID: " + request.getDonanteId()));
        
        if (!request.getAceptaConsentimiento()) {
            throw new ConsentimientoNoFirmadoException("El donante debe aceptar el consentimiento informado");
        }
        
        if (request.getFirmaConsentimiento() == null || request.getFirmaConsentimiento().trim().isEmpty()) {
            throw new ConsentimientoNoFirmadoException("La firma de consentimiento es obligatoria");
        }
        
        Consentimiento consentimiento;
        
        if (donante.getConsentimiento() != null) {
            consentimiento = donante.getConsentimiento();
            consentimiento.setAceptaConsentimiento(true);
            consentimiento.setFirmaConsentimiento(request.getFirmaConsentimiento());
        } else {
            consentimiento = Consentimiento.builder()
                    .donante(donante)
                    .aceptaConsentimiento(true)
                    .firmaConsentimiento(request.getFirmaConsentimiento())
                    .build();
            donante.asignarConsentimiento(consentimiento);
        }
        
        Consentimiento guardado = consentimientoRepository.save(consentimiento);
        log.info("Consentimiento registrado para donante ID: {}", donante.getId());
        
        return consentimientoMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public ConsentimientoResponse obtenerConsentimientoPorDonante(Long donanteId) {
        log.debug("Consultando consentimiento del donante ID: {}", donanteId);
        
        if (!donanteRepository.existsById(donanteId)) {
            throw new ResourceNotFoundException("Donante no encontrado con ID: " + donanteId);
        }
        
        Consentimiento consentimiento = consentimientoRepository.findByDonanteId(donanteId)
                .orElseThrow(() -> new ResourceNotFoundException("No hay consentimiento registrado para el donante ID: " + donanteId));
        
        return consentimientoMapper.toResponse(consentimiento);
    }
}