package com.auto_market.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @Configuration: Esta anotación le indica a Spring que esta clase
 * es una fuente de definiciones de beans (configuración para el contexto de la app).
 */
@Configuration
public class CorsConfig {

    /**
     * @Bean: Registra el objeto que retorna este método dentro del contenedor de Spring.
     * WebMvcConfigurer permite personalizar la configuración de Spring MVC (como CORS).
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // registry.addMapping("/**") aplica esta configuración a todas las rutas de tu API.
                registry.addMapping("/**")
                        // allowedOrigins: Define qué dominios externos pueden consumir tu API.
                        // Solo permitimos el puerto 5173 (Vite), lo cual es una buena práctica de seguridad.
                        .allowedOrigins("http://localhost:5173")

                        // allowedMethods: Lista los verbos HTTP que el frontend puede usar.
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")

                        // allowedHeaders: Permite enviar cualquier cabecera en la petición (como el token JWT).
                        .allowedHeaders("*")

                        // allowCredentials: Permite que el navegador envíe cookies o credenciales de autenticación.
                        // Necesario para que el Frontend mantenga la sesión o envíe credenciales de forma segura.
                        .allowCredentials(true);
            }
        };
    }
}