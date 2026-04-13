package com.passwordvalidator.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Propriedades de configuração da aplicação por ambiente.
 *
 * Carrega as configurações do application-{profile}.yml
 * Permite customização específica por ambiente (DEV/PRD)
 */
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String environment = "development";
    
    private CorsProperties cors = new CorsProperties();
    
    private SecurityProperties security = new SecurityProperties();

    // Getters e Setters
    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public CorsProperties getCors() {
        return cors;
    }

    public void setCors(CorsProperties cors) {
        this.cors = cors;
    }

    public SecurityProperties getSecurity() {
        return security;
    }

    public void setSecurity(SecurityProperties security) {
        this.security = security;
    }

    public boolean isProduction() {
        return "production".equalsIgnoreCase(environment);
    }

    public boolean isDevelopment() {
        return "development".equalsIgnoreCase(environment);
    }

    /**
     * Configurações de CORS
     */
    public static class CorsProperties {
        private List<String> allowedOrigins = new ArrayList<>();
        private boolean allowCredentials = false;
        private long maxAge = 3600;

        public List<String> getAllowedOrigins() {
            return allowedOrigins;
        }

        public void setAllowedOrigins(List<String> allowedOrigins) {
            this.allowedOrigins = allowedOrigins;
        }

        public boolean isAllowCredentials() {
            return allowCredentials;
        }

        public void setAllowCredentials(boolean allowCredentials) {
            this.allowCredentials = allowCredentials;
        }

        public long getMaxAge() {
            return maxAge;
        }

        public void setMaxAge(long maxAge) {
            this.maxAge = maxAge;
        }
    }

    /**
     * Configurações de Segurança
     */
    public static class SecurityProperties {
        private boolean hstsEnabled = true;
        private long hstsMaxAge = 31536000;
        private String cspPolicy = "default-src 'self'";
        private boolean customHeaders = true;

        public boolean isHstsEnabled() {
            return hstsEnabled;
        }

        public void setHstsEnabled(boolean hstsEnabled) {
            this.hstsEnabled = hstsEnabled;
        }

        public long getHstsMaxAge() {
            return hstsMaxAge;
        }

        public void setHstsMaxAge(long hstsMaxAge) {
            this.hstsMaxAge = hstsMaxAge;
        }

        public String getCspPolicy() {
            return cspPolicy;
        }

        public void setCspPolicy(String cspPolicy) {
            this.cspPolicy = cspPolicy;
        }

        public boolean isCustomHeaders() {
            return customHeaders;
        }

        public void setCustomHeaders(boolean customHeaders) {
            this.customHeaders = customHeaders;
        }
    }
}
