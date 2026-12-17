package com.devsu.ms_clientes_movimientos;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.CuentaEntity;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.CuentaJpaRepository;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.MovimientoJpaRepository;

@SpringBootTest
@AutoConfigureMockMvc
class MovimientoIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CuentaJpaRepository cuentaJpaRepository;

    @Autowired
    private MovimientoJpaRepository movimientoJpaRepository;

    private Long cuentaId;

    @BeforeEach
    void setUp() {
        movimientoJpaRepository.deleteAll();
        cuentaJpaRepository.deleteAll();

        CuentaEntity cuenta = new CuentaEntity();
        cuenta.setNumeroCuenta("225487");
        cuenta.setTipoCuenta("Corriente");
        cuenta.setSaldoInicial(new BigDecimal("100.00"));
        cuenta.setSaldoDisponible(new BigDecimal("100.00"));
        cuenta.setEstado(true);
        cuenta.setClienteId(2L);
        cuentaId = cuentaJpaRepository.save(cuenta).getId();
    }

    @Test
    void registrarDepositoDebeActualizarSaldoYRetornarMovimiento() throws Exception {
        String body = """
                {
                  "cuentaId": %d,
                  "fecha": "2022-02-10",
                  "tipoMovimiento": "Deposito",
                  "valor": 600
                }
                """.formatted(cuentaId);

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cuentaId", is(cuentaId.intValue())))
                .andExpect(jsonPath("$.tipoMovimiento", is("Deposito")))
                .andExpect(jsonPath("$.valor", is(600)))
                .andExpect(jsonPath("$.saldo", is(700.00)));

        CuentaEntity cuentaActualizada = cuentaJpaRepository.findById(cuentaId).orElseThrow();
        org.junit.jupiter.api.Assertions.assertEquals(new BigDecimal("700.00"), cuentaActualizada.getSaldoDisponible());
    }

    @Test
    void registrarRetiroSinSaldoDebeRetornarSaldoNoDisponible() throws Exception {
        String body = """
                {
                  "cuentaId": %d,
                  "fecha": "2022-02-10",
                  "tipoMovimiento": "Retiro",
                  "valor": -575
                }
                """.formatted(cuentaId);

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("Saldo no disponible")));

        CuentaEntity cuentaSinCambios = cuentaJpaRepository.findById(cuentaId).orElseThrow();
        org.junit.jupiter.api.Assertions.assertEquals(new BigDecimal("100.00"), cuentaSinCambios.getSaldoDisponible());
        org.junit.jupiter.api.Assertions.assertEquals(0, movimientoJpaRepository.count());
    }
}
