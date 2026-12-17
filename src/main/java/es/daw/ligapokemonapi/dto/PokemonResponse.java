package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PokemonResponse(
        Long id,
        String especie,
        String apodo,
        Integer nivel,
        LocalDate fechaCaptura,
        String entrenador) {
    public static record PokemonRequest(

            @NotBlank(message = "La especie es obligatoria")
            @Size(max = 50, message = "La especie no puede superar los 50 caracteres")
            String especie,

            @Size(max = 50, message = "El apodo no puede superar los 50 caracteres")
            String apodo,

            @NotNull(message = "El nivel es obligatorio")
            @Min(value = 1, message = "El nivel mínimo es 1")
            @Max(value = 100, message = "El nivel máximo es 100")
            Integer nivel,

            @NotNull(message = "El entrenador es obligatorio")
            Long entrenadorId) {


        //metodo auxiliar ej-> obtenerNombreCompleto

    }
}