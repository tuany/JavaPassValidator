package com.passwordvalidator.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * Configuração de segurança para a API de validação de senhas.
 *
 * Implementa as melhores práticas de segurança adaptadas por ambiente:
 * - DEV: Permissivo para desenvolvimento local
 * - PRD: Restritivo com HTTPS, HSTS, CSP forte
 *
 * Lê configurações de: app.security.* e app.cors.* do application-{profile}.yml
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AppProperties appProperties;

    /**
     * Configura a cadeia de filtros de segurança adaptada por ambiente.
     *
     * @param http builder de segurança HTTP
     * @return SecurityFilterChain configurada
     * @throws Exception em caso de erro de configuração
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Proteção CSRF desabilitada para endpoints públicos
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/v1/password/validate")
                )

                // Configuração de autorização
                .authorizeHttpRequests(authz -> authz
                        // Permite acesso público ao endpoint de validação de senha
                        .requestMatchers(HttpMethod.POST, "/api/v1/password/validate").permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/health", "/health/**").permitAll()

                        // Qualquer outra requisição requer autenticação
                        .anyRequest().authenticated()
                )

                // Configuração de headers de segurança HTTP adaptada por ambiente
                .headers(headers -> headers
                        .frameOptions(frameOptions -> frameOptions.deny())
                        .xssProtection(xss -> xss.and())
                        .contentSecurityPolicy(csp -> csp.policyDirectives(
                                appProperties.getSecurity().getCspPolicy()
                        ))
                );

        // HSTS: Ativar apenas em Produção
        if (appProperties.getSecurity().isHstsEnabled()) {
            http.headers(headers -> headers
                    .httpStrictTransportSecurity(hsts -> hsts
                            .includeSubDomains(true)
                            .maxAgeInSeconds(appProperties.getSecurity().getHstsMaxAge())
                    )
            );
        }

        // CORS
        http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

        return http.build();
    }

    /**
     * Configura CORS (Cross-Origin Resource Sharing) adaptado por ambiente.
     *
     * DEV: Múltiplas origens localhost para facilitar desenvolvimento
     * PRD: Origens específicas via variável de ambiente APP_ALLOWED_ORIGINS
     *
     * @return CorsConfigurationSource configurada
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // Usar origens configuradas em application-{profile}.yml
        configuration.setAllowedOrigins(appProperties.getCors().getAllowedOrigins());

        // Métodos HTTP permitidos
        configuration.setAllowedMethods(java.util.Arrays.asList(
                "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
        ));

        // Headers permitidos
        configuration.setAllowedHeaders(java.util.Arrays.asList(
                "Content-Type",
                "Authorization",
                "X-Requested-With",
                "X-CSRF-Token"
        ));

        // Headers que o cliente pode acessar
        configuration.setExposedHeaders(java.util.Arrays.asList(
                "Content-Type",
                "Authorization"
        ));

        // Permitir credenciais (configurável por ambiente)
        configuration.setAllowCredentials(appProperties.getCors().isAllowCredentials());

        // Cache de pré-flight (configurável por ambiente)
        configuration.setMaxAge(appProperties.getCors().getMaxAge());

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}
