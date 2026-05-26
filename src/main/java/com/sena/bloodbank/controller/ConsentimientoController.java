package com.sena.bloodbank.controller;

import com.sena.bloodbank.dto.ConsentimientoRequest;
import com.sena.bloodbank.dto.ConsentimientoResponse;
import com.sena.bloodbank.service.ConsentimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consentimientos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ConsentimientoController {

    private final ConsentimientoService consentimientoService;

    @PostMapping
    public ResponseEntity<ConsentimientoResponse> registrarConsentimiento(@Valid @RequestBody ConsentimientoRequest request) {
        return ResponseEntity.ok(consentimientoService.registrarConsentimiento(request));
    }

    @GetMapping("/{donanteId}")
    public ResponseEntity<ConsentimientoResponse> obtenerConsentimientoPorDonante(@PathVariable Long donanteId) {
        return ResponseEntity.ok(consentimientoService.obtenerConsentimientoPorDonante(donanteId));
    }
}