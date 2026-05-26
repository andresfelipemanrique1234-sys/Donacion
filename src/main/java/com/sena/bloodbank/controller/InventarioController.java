package com.sena.bloodbank.controller;

import com.sena.bloodbank.enums.TipoSangre;
import com.sena.bloodbank.dto.InventarioResponse;
import com.sena.bloodbank.service.InventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventario")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InventarioController {

    private final InventarioService inventarioService;

    @GetMapping
    public ResponseEntity<List<InventarioResponse>> consultarInventario() {
        return ResponseEntity.ok(inventarioService.consultarInventario());
    }

    @GetMapping("/{tipoSangre}")
    public ResponseEntity<InventarioResponse> consultarPorTipoSangre(@PathVariable TipoSangre tipoSangre) {
        return ResponseEntity.ok(inventarioService.consultarPorTipoSangre(tipoSangre));
    }
}