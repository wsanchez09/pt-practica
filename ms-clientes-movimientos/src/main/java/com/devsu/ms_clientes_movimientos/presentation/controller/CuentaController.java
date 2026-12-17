package com.devsu.ms_clientes_movimientos.presentation.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.ms_clientes_movimientos.application.dto.CuentaRequest;
import com.devsu.ms_clientes_movimientos.application.dto.CuentaResponse;
import com.devsu.ms_clientes_movimientos.application.service.CuentaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/cuentas")
@Tag(name = "Cuentas", description = "Operaciones de administración de cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @PostMapping
    @Operation(summary = "Crear cuenta")
    public ResponseEntity<CuentaResponse> crear(@Valid @RequestBody CuentaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cuentaService.crear(request));
    }

    @GetMapping
    @Operation(summary = "Listar cuentas")
    public ResponseEntity<List<CuentaResponse>> listar() {
        return ResponseEntity.ok(cuentaService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cuenta por ID")
    public ResponseEntity<CuentaResponse> getMethodName(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaService.obtenerPorId(id));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cuenta")
    public ResponseEntity<CuentaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CuentaRequest request) {
        return ResponseEntity.ok(cuentaService.actualizar(id, request));
    }
}
