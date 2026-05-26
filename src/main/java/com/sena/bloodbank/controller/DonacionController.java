package com.sena.bloodbank.controller;

import com.sena.bloodbank.dto.DonacionRequest;
import com.sena.bloodbank.dto.DonacionResponse;
import com.sena.bloodbank.service.DonacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donaciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DonacionController {

    private final DonacionService donacionService;

    @PostMapping
    public ResponseEntity<DonacionResponse> registrarDonacion(@Valid @RequestBody DonacionRequest request) {
        DonacionResponse response = donacionService.registrarDonacion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DonacionResponse>> listarDonaciones() {
        return ResponseEntity.ok(donacionService.listarDonaciones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DonacionResponse> obtenerDonacionPorId(@PathVariable Long id) {
        return ResponseEntity.ok(donacionService.obtenerDonacionPorId(id));
    }

    @GetMapping("/donante/{donanteId}")
    public ResponseEntity<List<DonacionResponse>> obtenerHistorialPorDonante(@PathVariable Long donanteId) {
        return ResponseEntity.ok(donacionService.obtenerHistorialPorDonante(donanteId));
    }
}