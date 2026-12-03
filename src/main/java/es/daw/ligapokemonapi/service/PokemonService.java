package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }

    public List<Pokemon> buscarPorEntrenadorId(Long entrenadorId) {
        //REGLAS DE NEGOCIO Y VALIDACIONES
        // 1. Comprobar que el id del entrenador existe
        if(!entrenadorRepository.existsById(entrenadorId)){
            throw new RecursoNoEncontradoException("No existe el Entrenador con id " + entrenadorId);
        }

        // 2. Obtener del repositorio los datos (lista de pokemon por id de entrenador)
        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }
}