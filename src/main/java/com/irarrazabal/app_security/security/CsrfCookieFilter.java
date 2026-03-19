package com.irarrazabal.app_security.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro personalizado que obtiene el CSRF token generado por Spring Security
 * y lo envía al cliente en un header de la respuesta.
 *
 * Esto es útil cuando el frontend (Angular, React, etc.)
 * necesita leer el token para enviarlo en las siguientes peticiones.
 *
 * Extiende OncePerRequestFilter para asegurar que se ejecute
 * solo una vez por cada request HTTP.
 */
public class CsrfCookieFilter extends OncePerRequestFilter {

    /**
     * Método principal del filtro.
     * Este método se ejecuta en cada request HTTP que pasa por la cadena de filtros.
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,     // request HTTP entrante
            HttpServletResponse response,   // respuesta HTTP que se enviará al cliente
            FilterChain filterChain         // cadena de filtros de Spring Security
    )
            throws ServletException, IOException {

        /**
         * Spring Security guarda el CSRF token dentro del request
         * como un atributo.
         *
         * Aquí lo recuperamos usando el nombre de la clase CsrfToken.
         */
        CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());

        /**
         * Verificamos que el token exista para evitar NullPointerException.
         */
        if (csrfToken != null) {

            /**
             * Enviamos el token al cliente en un header de la respuesta.
             *
             * csrfToken.getHeaderName() -> nombre del header (ej: X-CSRF-TOKEN)
             * csrfToken.getToken() -> valor del token generado por Spring Security
             */
            response.setHeader(csrfToken.getHeaderName(), csrfToken.getToken());
        }

        /**
         * Continuamos con la cadena de filtros.
         * Si no llamamos a esto, la request se detendría aquí
         * y nunca llegaría al controller.
         */
        filterChain.doFilter(request, response);
    }
}