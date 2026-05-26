package com.sena.bloodbank.service.impl;

import com.sena.bloodbank.domain.Donacion;
import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.domain.Inventario;
import com.sena.bloodbank.dto.DonacionRequest;
import com.sena.bloodbank.dto.DonacionResponse;
import com.sena.bloodbank.exception.ResourceNotFoundException;
import com.sena.bloodbank.mapper.DonacionMapper;
import com.sena.bloodbank.repository.DonacionRepository;
import com.sena.bloodbank.repository.DonanteRepository;
import com.sena.bloodbank.repository.InventarioRepository;
import com.sena.bloodbank.service.DonacionService;
import com.sena.bloodbank.util.CodigoGenerador;
import com.sena.bloodbank.validation.ValidacionDonante;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class DonacionServiceImpl implements DonacionService {

    private final DonacionRepository donacionRepository;
    private final DonanteRepository donanteRepository;
    private final InventarioRepository inventarioRepository;
    private final DonacionMapper donacionMapper;
    private final CodigoGenerador codigoGenerador;
    private final List<ValidacionDonante> validaciones;

    @Override
    public DonacionResponse registrarDonacion(DonacionRequest request) {
        log.info("Registrando donación para donante ID: {}", request.getDonanteId());
        
        Donante donante = donanteRepository.findById(request.getDonanteId())
                .orElseThrow(() -> new ResourceNotFoundException("Donante no encontrado con ID: " + request.getDonanteId()));
        
        validaciones.forEach(v -> v.validar(donante));
        
        Donacion donacion = Donacion.builder()
                .codigoDonacion(codigoGenerador.generarCodigo())
                .donante(donante)
                .cantidadMl(request.getCantidadMl())
                .fechaDonacion(LocalDate.now())
                .observaciones(request.getObservaciones())
                .build();
        
        Donacion guardada = donacionRepository.save(donacion);
        
        donante.setFechaUltimaDonacion(LocalDate.now());
        donanteRepository.save(donante);
        
        actualizarInventario(donante.getTipoSangre(), request.getCantidadMl());
        
        log.info("Donación registrada exitosamente con código: {}", guardada.getCodigoDonacion());
        return donacionMapper.toResponse(guardada);
    }

    private void actualizarInventario(com.sena.bloodbank.enums.TipoSangre tipoSangre, Integer cantidadMl) {
        Inventario inventario = inventarioRepository.findByTipoSangre(tipoSangre)
                .orElseGet(() -> Inventario.builder()
                        .tipoSangre(tipoSangre)
                        .cantidadTotalMl(0)
                        .unidadesDisponibles(0)
                        .build());
        
        inventario.setCantidadTotalMl(inventario.getCantidadTotalMl() + cantidadMl);
        inventario.setUnidadesDisponibles(inventario.getUnidadesDisponibles() + 1);
        
        inventarioRepository.save(inventario);
        log.debug("Inventario actualizado para tipo {}: +{}ml", tipoSangre.getValor(), cantidadMl);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DonacionResponse> listarDonaciones() {
        log.debug("Listando todas las donaciones");
        return donacionRepository.findAll()
                .stream()
                .map(donacionMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DonacionResponse obtenerDonacionPorId(Long id) {
        log.debug("Buscando donación por ID: {}", id);
        Donacion donacion = donacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donación no encontrada con ID: " + id));
        return donacionMapper.toResponse(donacion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DonacionResponse> obtenerHistorialPorDonante(Long donanteId) {
        log.debug("Consultando historial de donaciones para donante ID: {}", donanteId);
        return donacionRepository.findByDonanteIdOrderByFechaDonacionDesc(donanteId)
                .stream()
                .map(donacionMapper::toResponse)
                .toList();
    }
}