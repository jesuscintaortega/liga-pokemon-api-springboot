package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.entity.Entrenador;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;

    @GetMapping
    public ResponseEntity<List<Entrenador>> listar() {     // ← devolvemos la entidad
        return ResponseEntity.ok(entrenadorService.listar());
    }
}