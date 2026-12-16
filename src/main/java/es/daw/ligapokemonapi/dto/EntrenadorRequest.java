package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;

public class EntrenadorRequest {

    @NotNull(message = "No puede ser nulo")
    @Max(value=50, message = "El maximo de caracteres es 50")
    private String nombre;

    @NotNull(message = "NO puede ser nulo la ciudad")
    @Max(value=50, message = "No puede ser la ciudad mayor de 50 caracteres")
    private String ciudad;
}
