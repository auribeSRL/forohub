package foro.hub.challenge.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de autenticación que contiene el token JWT")
public record TokenResponse(
    @Schema(description = "Token JWT para autenticación en solicitudes posteriores", 
             example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    String token
) {
    public TokenResponse(String token) {
        this.token = token;
    }
}
