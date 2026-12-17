package com.devsu.ms_clientes_movimientos;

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
class MsClientesMovimientosApplicationTests {

	@Value("${local.server.port}")
	private int port;

	@Test
	void contextLoads() {
	}

	@Test
	void swaggerRespondeBajoContextPath() throws Exception {
		HttpResponse<String> openApi = get("/api/v3/api-docs");
		assertEquals(200, openApi.statusCode());
		assertTrue(openApi.body().contains("\"title\":\"API de clientes-movimientos\""));
		assertTrue(openApi.body().contains("\"/cuentas\""));
		assertTrue(openApi.body().contains("\"/movimientos\""));
		assertTrue(openApi.body().contains("\"/reportes\""));

		HttpResponse<String> swaggerUi = get("/api/swagger-ui/index.html");
		assertEquals(200, swaggerUi.statusCode());
		assertTrue(swaggerUi.body().contains("swagger-ui"));
	}

	private HttpResponse<String> get(String path) throws Exception {
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("http://localhost:" + port + path))
				.GET()
				.build();
		return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
	}

}
