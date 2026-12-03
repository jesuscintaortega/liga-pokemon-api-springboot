package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import es.daw.ligapokemonapi.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;
    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {
        List<Entrenador> entrenadores = entrenadorService.listAll();
        List <EntrenadorResponse> entrenadoresResponse = new ArrayList<>();

        entrenadores.forEach(entrenador -> entrenadoresResponse.add(entrenadorMapper.toDto(entrenador)));

        return ResponseEntity.ok(entrenadoresResponse); // ← devolvemos la entidad
    }
    //GET /api/v1/entrenadores/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> findById(@PathVariable("id") Long id) {
//        //1. Obtengo la entidad del entrenador.
//        Entrenador entrenador= entrenadorService.finddById(id);
//
//        //2. Convertir la entidad al dto
//        EntrenadorResponse respuesta= entrenadorMapper.toDto(entrenador);
//
//        //3. Devolver el HTTP response con ResponseEntity
//        return ResponseEntity.ok(respuesta);

    return ResponseEntity.ok(entrenadorMapper. toDto(entrenadorService.findById(id)));
    }

    //GET /api/v1/entrenadores/{id}/pokemon

    @GetMapping("/{id}/pokemon")
    public ResponseEntity<List<PokemonResponse>> findByPokemonByIdEntrenador(@PathVariable("id") Long idEntrenador) {
        List <PokemonResponse> pokemonResponse = new ArrayList<>();

//        List<Pokemon> pokemon=pokemonService.buscarPorEntrenadorId(idEntrenador);
//
//        for(Pokemon poke:pokemon){
//            pokemonResponse.add(pokemonMapper.toDto(poke));
//        }

        // FOR IMPERATIVO + LAMBDA
        pokemonService.buscarPorEntrenadorId(idEntrenador)
                .forEach(entrenador -> pokemonResponse.add(pokemonMapper.toDto(entrenador)));

        return ResponseEntity.ok(pokemonResponse);
    }
}