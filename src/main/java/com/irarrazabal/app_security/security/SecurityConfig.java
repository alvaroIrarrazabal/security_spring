package com.irarrazabal.app_security.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.addFilterBefore( new ApiKeyFilter(), BasicAuthenticationFilter.class );

        /**
         * Handler que define cómo se almacenará el CSRF token
         * dentro del request.
         */
        var requestHandler = new CsrfTokenRequestAttributeHandler();
        requestHandler.setCsrfRequestAttributeName("_csrf");

        /**
         * Configuración de autorización.
         * Estas rutas requieren autenticación.
         */
        http.authorizeHttpRequests(auth ->
                      //  auth.requestMatchers("/loans", "/balances", "/cards", "/accounts")
                auth
                        .requestMatchers("/loans","/balances").hasRole("USER")
                        .requestMatchers("/cards","/accounts").hasRole("ADMIN")
                        .anyRequest().permitAll()
                )

                /**
                 * Habilita login por formulario.
                 */
                .formLogin(Customizer.withDefaults())

                /**
                 * Habilita autenticación HTTP Basic.
                 */
                .httpBasic(Customizer.withDefaults())

                /**
                 * Habilita configuración CORS.
                 */
                .cors(Customizer.withDefaults())

                /**
                 * Configuración de CSRF.
                 */
                .csrf(csrf -> csrf

                        /**
                         * Define cómo se obtiene el token CSRF
                         * desde el request.
                         */
                        .csrfTokenRequestHandler(requestHandler)

                        /**
                         * Endpoints que NO requieren CSRF.
                         */
                        .ignoringRequestMatchers("/welcome", "/about_us")

                        /**
                         * Repositorio que guarda el token CSRF en una cookie.
                         * HttpOnly false permite que JavaScript lo lea.
                         */
                        .csrfTokenRepository(
                                CookieCsrfTokenRepository.withHttpOnlyFalse()
                        )
                )

                /**
                 * Agregamos nuestro filtro personalizado
                 * después de BasicAuthenticationFilter.
                 */
                .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Encoder de contraseñas.
     * (Solo para pruebas, no usar en producción).
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    /**
     * Configuración global de CORS.
     */
    @Bean
    CorsConfigurationSource corsConfigurationSource() {

        var config = new CorsConfiguration();

        /**
         * Permite requests desde cualquier origen.
         * (Para desarrollo).
         */
        config.setAllowedOrigins(List.of("*"));

        /**
         * Permite todos los métodos HTTP.
         */
        config.setAllowedMethods(List.of("*"));

        /**
         * Permite todos los headers.
         */
        config.setAllowedHeaders(List.of("*"));

        var source = new UrlBasedCorsConfigurationSource();

        /**
         * Aplica esta configuración a todas las rutas.
         */
        source.registerCorsConfiguration("/**", config);

        return source;
    }
}