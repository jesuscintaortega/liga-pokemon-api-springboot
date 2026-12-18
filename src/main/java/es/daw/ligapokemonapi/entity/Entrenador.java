package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "entrenador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Entrenador {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //^^^Mas profesional
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String ciudad;

    //cascade=CascadeType.REMOVE que hace, BUSCAR
    @OneToMany(fetch=FetchType.LAZY, mappedBy = "entrenador", cascade = CascadeType.REMOVE)
    @Builder.Default
    private List<Pokemon> pokemon = new ArrayList<>();

    //-------------- MÉTODOS HELPER ------------------
    // En Entrenador
    public void addPokemon(Pokemon pokemon) {
        pokemon.setEntrenador(this);    // lado propietario: esto es lo que se guarda
        this.pokemon.add(pokemon);      // lado inverso: para que Java esté sincronizado
    }

    public void removePokemon(Pokemon pokemon) {
        this.pokemon.remove(pokemon);
        pokemon.setEntrenador(null);
    }
}