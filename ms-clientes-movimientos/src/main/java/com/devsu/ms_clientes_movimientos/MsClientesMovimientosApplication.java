package com.devsu.ms_clientes_movimientos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "API de clientes-movimientos",
		version = "1.0.0",
		description = "API REST para administrar cuentas, movimientos y reportes de estado de cuenta."))
public class MsClientesMovimientosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsClientesMovimientosApplication.class, args);
	}

}
