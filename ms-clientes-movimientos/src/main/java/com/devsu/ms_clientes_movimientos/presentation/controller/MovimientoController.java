package com.devsu.ms_clientes_movimientos.presentation.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.ms_clientes_movimientos.application.dto.MovimientoRequest;
import com.devsu.ms_clientes_movimientos.application.dto.MovimientoResponse;
import com.devsu.ms_clientes_movimientos.application.service.MovimientoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/movimientos")
@Tag(name = "Movimientos", description = "Operaciones de consulta y registro de movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    @Operation(summary = "Registrar movimiento")
    public ResponseEntity<MovimientoResponse> crear(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.crear(request));
    }

    @GetMapping
    @Operation(summary = "Listar movimientos")
    public ResponseEntity <List<MovimientoResponse>> listar() {
        return ResponseEntity.ok(movimientoService.listar());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener movimiento por ID")
    public ResponseEntity<MovimientoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(movimientoService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar movimiento")
    public ResponseEntity<MovimientoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.ok(movimientoService.actualizar(id, request));
    }
    

}
