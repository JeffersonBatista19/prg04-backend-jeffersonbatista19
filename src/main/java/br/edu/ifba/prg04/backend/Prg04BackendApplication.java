package br.edu.ifba.prg04.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação Spring Boot.
 *
 * @SpringBootApplication é uma anotação composta que inclui:
 *   - @Configuration      → esta classe pode definir beans
 *   - @EnableAutoConfiguration → configura automaticamente o Spring
 *   - @ComponentScan      → varre os pacotes em busca de componentes
 */
@SpringBootApplication
public class Prg04BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(Prg04BackendApplication.class, args);
        System.out.println("=========================================");
        System.out.println(" PRG04 Backend rodando em:");
        System.out.println(" http://localhost:8080");
        System.out.println(" Console H2: http://localhost:8080/h2-console");
        System.out.println("=========================================");
    }
}
