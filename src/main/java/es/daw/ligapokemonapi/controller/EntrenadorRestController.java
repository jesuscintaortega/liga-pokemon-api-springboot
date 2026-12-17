package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import es.daw.ligapokemonapi.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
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

@PostMapping
    public ResponseEntity<EntrenadorResponse> create(@Valid@RequestBody EntrenadorRequest entrenadorRequest) {
    Entrenador entrenador= entrenadorMapper.toEntity(entrenadorRequest);

    Entrenador creado = entrenadorService.crear(entrenador);

    URI uri = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/pokemon
            .path("/{id}")                                       // .../pokemon/{id}
            .buildAndExpand(creado.getId())                   // .../pokemon/8
            .toUri();

    // http status 201
    // cabecera location con uri ejecutada (endpoint)
    return ResponseEntity.created(uri).body(entrenadorMapper.toDto(creado));

    //Sin Location
    //return ResponseEntity.status(HttpStatus.CREATED).body(entrenadorMapper.toDto(creado));
}

@PutMapping("/id")
    public ResponseEntity<EntrenadorResponse> update(@PathVariable ("id") Long id,@Valid  @RequestBody EntrenadorRequest entrenadorRequest) {
        //Entrenador entrenador = entrenadorMapper.toEntity(entrenadorRequest);
        Entrenador actualizado=entrenadorService.actualizar(id, entrenadorRequest);

        return ResponseEntity.ok(entrenadorMapper.toDto(actualizado));

}

    //DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable("id") Long id) {
        entrenadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
