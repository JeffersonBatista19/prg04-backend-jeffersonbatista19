package br.edu.ifba.prg04.backend.infrastructure.config;

// Aula 19: só mudei esta classe de pasta (config -> infrastructure/config).

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CONFIGURAÇÃO — CORS (Cross-Origin Resource Sharing)
 *
 * Permite que o frontend (React em localhost:3000) acesse a API
 * sem ser bloqueado pelo navegador por "origem diferente".
 *
 * Sem esta configuração, o browser bloqueia requisições de
 * http://localhost:3000 para http://localhost:8080.
 *
 * @Configuration → marca esta classe como configuração do Spring
 */
@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry
                    // Aplica a todas as rotas da API
                    .addMapping("/**")
                    // Origens permitidas (em produção, troque * pela URL do seu frontend)
                    .allowedOrigins("*")
                    // Métodos HTTP permitidos
                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                    // Headers permitidos
                    .allowedHeaders("*");
            }
        };
    }
}
