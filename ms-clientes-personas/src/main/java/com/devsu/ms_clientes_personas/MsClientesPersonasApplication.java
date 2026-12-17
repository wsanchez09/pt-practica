package com.devsu.ms_clientes_personas;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "API de clientes-personas",
		version = "1.0.0",
		description = "API REST para administrar clientes y sus datos personales."))
public class MsClientesPersonasApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsClientesPersonasApplication.class, args);
	}

}
