package com.irarrazabal.app_security.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;


@Service
public class JWTService {

    // Se inyecta kwtsecret desde application.properties
    @Value("${jwt.secret}")
    private String jwtSecret;

    // Tiempo de expiración del token (en segundos)
    @Value("${jwt.expiration}")
    private long jwtExpiration;

    private static final String ROLES = "ROLES";

    // Key ya procesada (mejor rendimiento)
    private Key key;

    /**
     * Se ejecuta una sola vez al iniciar la app.
     * Convierte el string del secret en una Key válida para JWT.
     */
    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Obtiene TODOS los claims (datos) del token.
     * Aquí se valida firma y estructura del JWT.
     */
    private Claims getAllClaimsFromToken(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key) // usa la key cacheada
                .build()
                .parseClaimsJws(token) // valida token
                .getBody(); // devuelve los claims
    }


     // Método genérico para obtener cualquier dato del token.
    // Usa una función para decidir qué claim devolver.

    public <T> T getClaimsFromToken(String token, Function<Claims, T> claimsResolver) {
        var claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Obtiene la fecha de expiración del token.
     */
    private Date getExpirationDateFromToken(String token) {
        return this.getClaimsFromToken(token, Claims::getExpiration);
    }

    /**
     * Verifica si el token está expirado.
     */
    private Boolean isTokenExpired(String token) {
        var expirationDate = this.getExpirationDateFromToken(token);
        return expirationDate.before(new Date());
    }

    /**
     * Obtiene el username (subject) desde el token.
     */
    public String getUsernameFromToken(String token) {
        return this.getClaimsFromToken(token, Claims::getSubject);
    }

    /**
     * Valida el token:
     * ✔ que el username coincida
     * ✔ que no esté expirado
     */
    public Boolean validateToken(String token, UserDetails userDetails){
        var usernameFromJWT = this.getUsernameFromToken(token);
        var usernameFromUserDetails = userDetails.getUsername();

        return (usernameFromUserDetails.equals(usernameFromJWT)
                && !isTokenExpired(token));
    }

    /**
     * Genera un token JWT.
     * Incluye los roles como claim.
     */
    public String generateToken(UserDetails userDetails){

        Map<String, Object> claims = Map.of(
                ROLES,
                userDetails.getAuthorities()
                        .stream()
                        .map(auth -> auth.getAuthority()) // ROLE_ADMIN, ROLE_USER
                        .toList()
        );

        return this.getToken(claims, userDetails.getUsername());
    }

    /**
     * Construye el token JWT:
     * ✔ claims
     * ✔ subject (usuario)
     * ✔ fecha creación
     * ✔ expiración
     * ✔ firma
     */
    private String getToken(Map<String, Object> claims, String subject) {

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration * 1000))
                .signWith(key, SignatureAlgorithm.HS256) // firma con clave segura
                .compact();
    }

    /**
     * Obtiene los roles desde el token.
     * Maneja correctamente el casteo seguro.
     */
    public List<String> getRolesFromToken(String token) {
        return this.getClaimsFromToken(token, claims -> {
            Object roles = claims.get(ROLES);

            // Validación segura (evita ClassCastException)
            if (roles instanceof List<?>) {
                return ((List<?>) roles)
                        .stream()
                        .map(Object::toString)
                        .toList();
            }

            return List.of(); // fallback seguro
        });
    }
}
