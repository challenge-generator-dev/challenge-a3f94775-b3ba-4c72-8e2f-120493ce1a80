package application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/*
 * Punto de entrada del servicio de inventario.
 * Arquitectura en capas estandar: domain (entidades y modelos de entrada),
 * application (servicios, controladores y validadores) e infrastructure (repositorios JPA).
 * Los paquetes de cada capa se declaran explicitamente para que Spring encuentre
 * todos los componentes, aunque vivan fuera del paquete de esta clase.
 */
@SpringBootApplication(scanBasePackages = {"application", "domain", "infrastructure"})
@EntityScan(basePackages = "domain")
@EnableJpaRepositories(basePackages = "infrastructure")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}