package foro.hub.challenge.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El formato del correo electrónico no es válido")
        @Size(max = 100, message = "El correo electrónico no puede tener más de 100 caracteres")
        String username,
        @NotBlank(message = "La contraseña no puede estar vacía")
        String password
) {}
