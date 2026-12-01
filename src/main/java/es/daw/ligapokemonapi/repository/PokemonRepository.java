package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

}
