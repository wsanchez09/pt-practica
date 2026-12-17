package com.devsu.ms_clientes_personas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
		webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
		properties = "server.servlet.context-path=/api")
class MsClientesPersonasApplicationTests {

	@Value("${local.server.port}")
	private int port;

	@Test
	void contextLoads() {
	}

	@Test
	void swaggerRespondeBajoContextPath() throws Exception {
		HttpResponse<String> openApi = get("/api/v3/api-docs");
		assertEquals(200, openApi.statusCode());
		assertTrue(openApi.body().contains("\"title\":\"API de clientes-personas\""));
		assertTrue(openApi.body().contains("\"/clientes\""));

		HttpResponse<String> swaggerUi = get("/api/swagger-ui/index.html");
		assertEquals(200, swaggerUi.statusCode());
		assertTrue(swaggerUi.body().contains("swagger-ui"));
	}

	@Test
	void crearClienteAceptaClienteIdYEstadoNoNulos() throws Exception {
		String body = """
				{
				  "nombre": "Jose Lema",
				  "genero": "M",
				  "edad": 30,
				  "identificacion": "0102030401",
				  "direccion": "Otavalo sn y principal",
				  "telefono": "098254785",
				  "clienteId": 1,
				  "contrasena": "1234",
				  "estado": true
				}
				""";
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("http://localhost:" + port + "/api/clientes"))
				.header("Content-Type", "application/json")
				.POST(HttpRequest.BodyPublishers.ofString(body))
				.build();
		HttpResponse<String> response = HttpClient.newHttpClient()
				.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(201, response.statusCode());
	}

	private HttpResponse<String> get(String path) throws Exception {
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("http://localhost:" + port + path))
				.GET()
				.build();
		return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
	}

}
