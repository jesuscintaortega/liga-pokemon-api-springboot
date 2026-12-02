package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

//    public Pokemon findByApodo(String name);
//
//    public Pokemon findByApodoAndEspecie(String apodo, String especie);
//
//    public List<Pokemon> findByApodoIn (List<String> apodo);
}
