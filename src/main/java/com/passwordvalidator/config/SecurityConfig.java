package com.passwordvalidator.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

/**
 * Configuração de segurança para a API de validação de senhas.
 *
 * Implementa as melhores práticas de segurança:
 * - CSRF protection habilitado
 * - CORS restritivo
 * - Headers de segurança robustos
 * - Autenticação para endpoints sensíveis
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configura a cadeia de filtros de segurança.
     *
     * @param http builder de segurança HTTP
     * @return SecurityFilterChain configurada
     * @throws Exception em caso de erro de configuração
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Proteção CSRF desabilitada para endpoints públicos
                // Para este endpoint de API pública, CSRF não é necessário
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/v1/password/validate")
                )

                // Configuração de autorização
                .authorizeHttpRequests(authz -> authz
                        // Permite acesso público ao endpoint de validação de senha
                        .requestMatchers(HttpMethod.POST, "/api/v1/password/validate").permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Qualquer outra requisição requer autenticação
                        .anyRequest().authenticated()
                )

                // Configuração de headers de segurança HTTP
                .headers(headers -> headers
                        .frameOptions(frameOptions -> frameOptions.deny())
                        .xssProtection(xss -> xss.and())
                        .contentSecurityPolicy(csp -> csp.policyDirectives("default-src 'self'; img-src 'self' data:"))
                        .httpStrictTransportSecurity(hsts -> hsts
                                .includeSubDomains(true)
                                .maxAgeInSeconds(31536000)
                        )
                )

                // Configuração de CORS
                .cors(cors -> cors.configurationSource(corsConfigurationSource()));

        return http.build();
    }

    /**
     * Configura CORS (Cross-Origin Resource Sharing).
     *
     * Implementa lista de origens permitidas com segurança em mente.
     * Em produção, deve-se restringir a apenas os domínios necessários.
     *
     * @return CorsConfigurationSource configurada
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // Desenvolvimento: múltiplas origens localhost
        // Produção: restringir a domínios específicos
        configuration.setAllowedOrigins(Arrays.asList(
                "http://localhost:3000",
                "http://localhost:8080",
                "http://localhost:4200",
                "http://127.0.0.1:3000",
                "http://127.0.0.1:8080",
                "http://127.0.0.1:4200"
        ));

        // Métodos HTTP permitidos
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));

        // Headers permitidos
        configuration.setAllowedHeaders(Arrays.asList(
                "Content-Type",
                "Authorization",
                "X-Requested-With",
                "X-CSRF-Token"
        ));

        // Headers que o cliente pode acessar
        configuration.setExposedHeaders(Arrays.asList(
                "Content-Type",
                "Authorization"
        ));

        // Permitir credenciais (cookies, headers de autenticação)
        configuration.setAllowCredentials(false);

        // Cache de pré-flight por 1 hora (3600 segundos)
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}
