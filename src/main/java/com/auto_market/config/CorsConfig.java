package com.auto_market.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @Configuration: Esta anotación le indica a Spring que esta clase
 * es una fuente de definiciones de beans.
 */
@Configuration
public class CorsConfig {

    /**
     * @Bean: Registra el objeto que retorna este método dentro del contenedor de Spring.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // registry.addMapping("/**") aplica esta configuración a todas las rutas de tu API.
                registry.addMapping("/**")
                        // allowedOrigins: Permitimos ambos puertos de Vite (5173 y 5175)
                        .allowedOrigins("http://localhost:5173", "http://localhost:5175")

                        // allowedMethods: Lista los verbos HTTP que el frontend puede usar.
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")

                        // allowedHeaders: Permite enviar cualquier cabecera en la petición.
                        .allowedHeaders("*")

                        // allowCredentials: Permite enviar credenciales (como el Token JWT).
                        .allowCredentials(true);
            }
        };
    }
}