package com.papois.lanchonete;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal do Spring Boot.
 * Caso você já tenha seu próprio projeto Spring Initializr criado,
 * basta copiar os pacotes (model, repository, service, controller,
 * dto, view, exception) para dentro do seu projeto e ignorar esta
 * classe se já existir uma equivalente.
 */
@SpringBootApplication
public class PapoisLanchoneteApplication {
    public static void main(String[] args) {
        SpringApplication.run(PapoisLanchoneteApplication.class, args);
    }
}
