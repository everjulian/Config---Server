package com.unibe.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
// Esta anotación es la magia del proyecto. Puse esto aquí para decirle a Spring Boot
// que este proyecto actuará como nuestro Servidor Central de Configuración.
@EnableConfigServer
public class ConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServerApplication.class, args);
	}
}
