package com.cesde.testinglab;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TestinglabApplicationTests {

	@Test
	void contextLoads() {
		// Verifica que el contexto de Spring carga correctamente
	}

	@Test
	void simpleMathTest() {
		assertThat(2 + 2).isEqualTo(4);

		// En realidad No prueba lógica del sistema, pero valida que la aplicación
		// arranque correctamente y que el entorno de pruebas esté bien configurado.

	}
}