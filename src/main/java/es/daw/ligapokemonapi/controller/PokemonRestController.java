package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.dto.PokemonUpdateRequest;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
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
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonRestController {

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listar() {
        List<PokemonResponse> respuesta = new ArrayList<>();
        for (Pokemon pokemon : pokemonService.listar()) {
            respuesta.add(pokemonMapper.toDto(pokemon));
        }
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> buscar(@PathVariable("id") Long id) {
        return ResponseEntity.ok(pokemonMapper.toDto(pokemonService.buscarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<PokemonResponse> capturar(@Valid @RequestBody PokemonResponse.PokemonRequest request) {
        Pokemon pokemon = pokemonMapper.toEntity(request);
        Pokemon capturado = pokemonService.capturar(pokemon, request.entrenadorId());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/pokemon
                .path("/{id}")                                       // .../pokemon/{id}
                .buildAndExpand(capturado.getId())                   // .../pokemon/8
                .toUri();

        // http status 201
        // cabecera location con uri ejecutada (endpoint)
        //return ResponseEntity.created(uri).body(pokemonMapper.toDto(capturado));

        //Sin Location
        return ResponseEntity.status(HttpStatus.CREATED).body(pokemonMapper.toDto(capturado));
    }

    //UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<PokemonResponse> entrenar(@PathVariable Long id, @Valid @RequestBody PokemonUpdateRequest request) {
        //Pokemon entrenado = pokemonService.entrenar(id, request.apodo(), request.nivel());

        //Mejora
        Pokemon entrenado= pokemonService.entrenar(id, request);
        return ResponseEntity.ok(pokemonMapper.toDto(entrenado));
    }


    //DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pokemonService.liberar(id);
        return ResponseEntity.noContent().build();
    }


}