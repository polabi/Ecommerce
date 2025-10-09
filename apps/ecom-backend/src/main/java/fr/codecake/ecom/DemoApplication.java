package fr.codecake.ecom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicación principal de E-commerce Backend.
 * 
 * <p>Esta clase es el punto de entrada de la aplicación Spring Boot que implementa
 * una API REST para un sistema de e-commerce. La aplicación utiliza una arquitectura
 * hexagonal para mantener una separación clara entre el dominio de negocio y la
 * infraestructura.</p>
 * 
 * <p><strong>Características principales:</strong></p>
 * <ul>
 *   <li>API REST para gestión de productos, usuarios y órdenes</li>
 *   <li>Autenticación y autorización con Spring Security</li>
 *   <li>Persistencia con JPA/Hibernate y PostgreSQL</li>
 *   <li>Migraciones de base de datos con Liquibase</li>
 * </ul>
 * 
 * <p><strong>Puertos por defecto:</strong></p>
 * <ul>
 *   <li>Aplicación: {@code http://localhost:8080}</li>
 *   <li>Base de datos PostgreSQL: {@code localhost:5432}</li>
 * </ul>
 * 
 * @author Equipo de desarrollo E-commerce
 * @version 0.0.1-SNAPSHOT
 * @since 2025
 */
@SpringBootApplication
public class DemoApplication {

	/**
	 * Método principal que inicia la aplicación Spring Boot.
	 * 
	 * <p>Configuración automática habilitada incluye:</p>
	 * <ul>
	 *   <li>Configuración JPA y conexión a base de datos</li>
	 *   <li>Configuración de seguridad</li>
	 *   <li>Configuración de controladores REST</li>
	 *   <li>Migraciones automáticas de Liquibase</li>
	 * </ul>
	 * 
	 * @param args argumentos de línea de comandos (no utilizados)
	 */
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
