package com.devsu.ms_clientes_movimientos.application.service;

import org.springframework.stereotype.Service;

import com.devsu.ms_clientes_movimientos.application.dto.CuentaRequest;
import com.devsu.ms_clientes_movimientos.application.dto.CuentaResponse;
import com.devsu.ms_clientes_movimientos.application.mapper.CuentaDtoMapper;
import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;
import com.devsu.ms_clientes_movimientos.domain.exception.CuentaDuplicadaException;
import com.devsu.ms_clientes_movimientos.domain.exception.CuentaNotFoundException;
import com.devsu.ms_clientes_movimientos.domain.port.out.CuentaRepositoryPort;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CuentaService {

     private final CuentaRepositoryPort cuentaRepository;
    private final CuentaDtoMapper mapper;

    public CuentaService(CuentaRepositoryPort cuentaRepository, CuentaDtoMapper mapper) {
        this.cuentaRepository = cuentaRepository;
        this.mapper = mapper;
    }

    @Transactional
    public CuentaResponse crear(CuentaRequest request) {
        if (cuentaRepository.existsByNumeroCuenta(request.numeroCuenta())) {
            throw new CuentaDuplicadaException(request.numeroCuenta());
        }

        Cuenta cuenta = mapper.toDomain(request);
        cuenta.setSaldoDisponible(request.saldoInicial()); // saldo disponible inicia igual al inicial

        Cuenta guardada = cuentaRepository.save(cuenta);
        return mapper.toResponse(guardada);
    }

    @Transactional(readOnly = true)
    public List<CuentaResponse> listar() {
        return cuentaRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CuentaResponse obtenerPorId(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNotFoundException(id));
        return mapper.toResponse(cuenta);
    }

    @Transactional
    public CuentaResponse actualizar(Long id, CuentaRequest request) {
        Cuenta existente = cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNotFoundException(id));

        // Si cambia el número de cuenta, valida que no choque con otra cuenta
        if (!existente.getNumeroCuenta().equals(request.numeroCuenta())
                && cuentaRepository.existsByNumeroCuenta(request.numeroCuenta())) {
            throw new CuentaDuplicadaException(request.numeroCuenta());
        }

        existente.setNumeroCuenta(request.numeroCuenta());
        existente.setTipoCuenta(request.tipoCuenta());
        existente.setSaldoInicial(request.saldoInicial());
        existente.setEstado(request.estado());
        existente.setClienteId(request.clienteId());
        // Nota: saldoDisponible normalmente lo modifican los movimientos según el enunciado de (F2).
        // Para CRU básico no lo recalculamos aquí.

        Cuenta actualizada = cuentaRepository.save(existente);
        return mapper.toResponse(actualizada);
    }

}
