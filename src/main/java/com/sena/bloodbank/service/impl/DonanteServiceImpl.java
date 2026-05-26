package com.sena.bloodbank.service.impl;

import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.dto.DonanteRequest;
import com.sena.bloodbank.dto.DonanteResponse;
import com.sena.bloodbank.exception.BusinessException;
import com.sena.bloodbank.exception.ResourceNotFoundException;
import com.sena.bloodbank.mapper.DonanteMapper;
import com.sena.bloodbank.repository.DonanteRepository;
import com.sena.bloodbank.service.DonanteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class DonanteServiceImpl implements DonanteService {

    private final DonanteRepository donanteRepository;
    private final DonanteMapper donanteMapper;

    @Override
    public DonanteResponse registrarDonante(DonanteRequest request) {
        log.info("Registrando nuevo donante con documento: {}", request.getDocumento());
        
        if (donanteRepository.existsByDocumento(request.getDocumento())) {
            throw new BusinessException("Ya existe un donante con el documento: " + request.getDocumento());
        }
        
        Donante donante = donanteMapper.toEntity(request);
        Donante guardado = donanteRepository.save(donante);
        
        log.info("Donante registrado exitosamente con ID: {}", guardado.getId());
        return donanteMapper.toResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DonanteResponse> listarDonantes() {
        log.debug("Listando todos los donantes");
        return donanteRepository.findAll()
                .stream()
                .map(donanteMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DonanteResponse obtenerDonantePorId(Long id) {
        log.debug("Buscando donante por ID: {}", id);
        Donante donante = donanteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donante no encontrado con ID: " + id));
        return donanteMapper.toResponse(donante);
    }

    @Override
    public DonanteResponse actualizarDonante(Long id, DonanteRequest request) {
        log.info("Actualizando donante con ID: {}", id);
        
        Donante donante = donanteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donante no encontrado con ID: " + id));
        
        if (!donante.getDocumento().equals(request.getDocumento()) 
                && donanteRepository.existsByDocumento(request.getDocumento())) {
            throw new BusinessException("Ya existe otro donante con el documento: " + request.getDocumento());
        }
        
        donanteMapper.updateEntityFromRequest(request, donante);
        Donante actualizado = donanteRepository.save(donante);
        
        log.info("Donante actualizado exitosamente: {}", id);
        return donanteMapper.toResponse(actualizado);
    }

    @Override
    public void eliminarDonante(Long id) {
        log.info("Eliminando donante con ID: {}", id);
        
        if (!donanteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Donante no encontrado con ID: " + id);
        }
        
        donanteRepository.deleteById(id);
        log.info("Donante eliminado exitosamente: {}", id);
    }
}