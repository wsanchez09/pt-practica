package com.devsu.ms_clientes_movimientos.presentation.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.ms_clientes_movimientos.application.dto.EstadoCuentaReporteResponse;
import com.devsu.ms_clientes_movimientos.application.service.ReporteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/reportes")
@Tag(name = "Reportes", description = "Reportes de estado de cuenta")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping
    @Operation(summary = "Generar estado de cuenta",
            description = "Filtra por cliente y por rango de fechas en formato yyyy-MM-dd.")
    public ResponseEntity<List<EstadoCuentaReporteResponse>> estadoCuenta(
            @RequestParam(name = "clienteId", required = false) Long clienteId,
            @RequestParam(name = "cliente", required = false) Long cliente,
            @RequestParam(name = "fechaInicio", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(name = "fechaFin", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam(name = "fecha", required = false) String fechaRango) {

        Long clienteFiltro = clienteId != null ? clienteId : cliente;
        LocalDate inicio = fechaInicio;
        LocalDate fin = fechaFin;

        if ((inicio == null || fin == null) && fechaRango != null && !fechaRango.isBlank()) {
            LocalDate[] rango = parseRangoFechas(fechaRango);
            inicio = rango[0];
            fin = rango[1];
        }

        return ResponseEntity.ok(reporteService.generarEstadoCuenta(clienteFiltro, inicio, fin));
    }

    private LocalDate[] parseRangoFechas(String fechaRango) {
        String normalizado = fechaRango.trim();
        String separador = null;
        if (normalizado.contains(",")) {
            separador = ",";
        } else if (normalizado.contains("|")) {
            separador = "\\|";
        } else if (normalizado.contains("/")) {
            // No separador de rango; formato inesperado
            separador = null;
        }

        if (separador != null) {
            String[] partes = normalizado.split(separador);
            if (partes.length == 2) {
                return new LocalDate[] { parseFecha(partes[0]), parseFecha(partes[1]) };
            }
        }

        // Soporta "yyyy-MM-dd a yyyy-MM-dd" o "yyyy-MM-dd_yyyy-MM-dd"
        String[] partes = normalizado.split("\\s+a\\s+|_");
        if (partes.length == 2) {
            return new LocalDate[] { parseFecha(partes[0]), parseFecha(partes[1]) };
        }

        throw new IllegalArgumentException(
                "Formato de fecha invalido. Use fechaInicio/fechaFin (yyyy-MM-dd) o fecha=yyyy-MM-dd,yyyy-MM-dd");
    }

    private LocalDate parseFecha(String valor) {
        try {
            return LocalDate.parse(valor.trim());
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Formato de fecha invalido: " + valor.trim() + ". Use yyyy-MM-dd");
        }
    }
}
