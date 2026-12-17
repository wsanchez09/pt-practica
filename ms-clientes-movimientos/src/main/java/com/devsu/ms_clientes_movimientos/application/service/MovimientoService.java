package com.devsu.ms_clientes_movimientos.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.ms_clientes_movimientos.application.dto.MovimientoRequest;
import com.devsu.ms_clientes_movimientos.application.dto.MovimientoResponse;
import com.devsu.ms_clientes_movimientos.application.mapper.MovimientoDtoMapper;
import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;
import com.devsu.ms_clientes_movimientos.domain.entities.Movimiento;
import com.devsu.ms_clientes_movimientos.domain.exception.CuentaNotFoundException;
import com.devsu.ms_clientes_movimientos.domain.exception.MovimientoNotFoundException;
import com.devsu.ms_clientes_movimientos.domain.exception.SaldoNoDisponibleException;
import com.devsu.ms_clientes_movimientos.domain.port.out.CuentaRepositoryPort;
import com.devsu.ms_clientes_movimientos.domain.port.out.MovimientoRepositoryPort;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MovimientoService {

    private final MovimientoRepositoryPort movimientoRepositoryPort;
    private final CuentaRepositoryPort cuentaRepositoryPort;
    private final MovimientoDtoMapper mapper;

    public MovimientoService(MovimientoRepositoryPort movimientoRepositoryPort,
            CuentaRepositoryPort cuentaRepositoryPort, MovimientoDtoMapper mapper) {
        this.movimientoRepositoryPort = movimientoRepositoryPort;
        this.cuentaRepositoryPort = cuentaRepositoryPort;
        this.mapper = mapper;
    }

    @Transactional
    public MovimientoResponse crear(MovimientoRequest request) {
        Cuenta cuenta = cuentaRepositoryPort.findById(request.cuentaId())
                .orElseThrow(() -> new CuentaNotFoundException(request.cuentaId()));

        BigDecimal nuevoSaldo = cuenta.getSaldoDisponible().add(request.valor()); //El nuevo saldo puede ser positivo o negativo

        //Si el movimiento deja el saldo negativo lo rechazamos. Levantamos la exception
        if(nuevoSaldo.compareTo(BigDecimal.ZERO) < 0 ) throw new SaldoNoDisponibleException();
        
        cuenta.setSaldoDisponible(nuevoSaldo);
        cuentaRepositoryPort.save(cuenta);

        Movimiento movimiento = mapper.toDomain(request);
        movimiento.setSaldo(nuevoSaldo); 

        Movimiento guardado = movimientoRepositoryPort.save(movimiento);
        return mapper.toResponse(movimiento);
    }

    @Transactional(readOnly = true)
    public List<MovimientoResponse> listar() {
        return movimientoRepositoryPort.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public MovimientoResponse obtenerPorId(Long id) {
        Movimiento movimiento = movimientoRepositoryPort.findById(id).orElseThrow(()-> new MovimientoNotFoundException(id));
        return mapper.toResponse(movimiento);
    }

    @Transactional
    public MovimientoResponse actualizar(Long id, MovimientoRequest request){
        Movimiento existente = movimientoRepositoryPort.findById(id).orElseThrow(() -> new MovimientoNotFoundException(id));

        Cuenta cuenta = cuentaRepositoryPort.findById(request.cuentaId()).orElseThrow(()-> new CuentaNotFoundException(request.cuentaId()));

        //Aplicaremos una estrategia para mantener el saldo de forma consistente, cosa que si ocurre un revert lo llevara al saldo anterior
        BigDecimal saldoRevertido = cuenta.getSaldoDisponible().subtract(existente.getValor());
        BigDecimal nuevoSaldo = saldoRevertido.add(request.valor());

        if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) throw new SaldoNoDisponibleException();

        cuenta.setSaldoDisponible(nuevoSaldo);
        cuentaRepositoryPort.save(cuenta);

        existente.setCuentaId(request.cuentaId());
        existente.setFecha(request.fecha());
        existente.setTipoMovimiento(request.tipoMovimiento());
        existente.setValor(request.valor());
        existente.setSaldo(nuevoSaldo);

        Movimiento actualizado = movimientoRepositoryPort.save(existente);
        return mapper.toResponse(actualizado);
    }
}
