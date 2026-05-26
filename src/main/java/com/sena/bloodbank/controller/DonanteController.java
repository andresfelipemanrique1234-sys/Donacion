package com.sena.bloodbank.controller;

import com.sena.bloodbank.dto.DonanteRequest;
import com.sena.bloodbank.dto.DonanteResponse;
import com.sena.bloodbank.service.DonanteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donantes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DonanteController {

    private final DonanteService donanteService;

    @PostMapping
    public ResponseEntity<DonanteResponse> registrarDonante(@Valid @RequestBody DonanteRequest request) {
        DonanteResponse response = donanteService.registrarDonante(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DonanteResponse>> listarDonantes() {
        return ResponseEntity.ok(donanteService.listarDonantes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DonanteResponse> obtenerDonantePorId(@PathVariable Long id) {
        return ResponseEntity.ok(donanteService.obtenerDonantePorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DonanteResponse> actualizarDonante(
            @PathVariable Long id,
            @Valid @RequestBody DonanteRequest request) {
        return ResponseEntity.ok(donanteService.actualizarDonante(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDonante(@PathVariable Long id) {
        donanteService.eliminarDonante(id);
        return ResponseEntity.noContent().build();
    }
}