package com.turnero.generico.back_turnero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan; // <-- IMPORTAR ESTO

@SpringBootApplication
@EntityScan(basePackages = { "com.turnero.generico.back_turnero.entity" }) // <-- ¡AÑADIR ESTA LÍNEA!
public class BackTurneroApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackTurneroApplication.class, args);
	}
}
