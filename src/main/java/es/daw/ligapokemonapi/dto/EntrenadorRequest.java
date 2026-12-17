package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.*;

public record EntrenadorRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
        String nombre,

        @NotBlank(message = "La ciudad es obligatoria")
        @Size(max = 50, message = "La ciudad no puede superar los 50 caracteres")
        String ciudad) {
}