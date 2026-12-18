package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.ConflictoException;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;

    public List<Entrenador> listAll(){
        return entrenadorRepository.findAll();
    }

    public Entrenador findById(Long id){

//        Optional<Entrenador> entrenadorOpt=entrenadorRepository.findById(id);
//        Entrenador entrenador= entrenadorOpt.get();
//        String cadena= entrenadorOpt.map(Entrenador::toString).get();
//            if(entrenadorOpt.isPresent()) {
//
//            }
//        if(entrenadorOpt.isEmpty()){}
        //------------------------------------------------

        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Entrenador con el id: " + id));
    }

    // -----------RETOS
    public Entrenador crear(Entrenador entrenador) {
        //No tiene campos a calcular


        //Regla de negocio: Verificar que el campo nombre del entrenador no exista en BD. Unique
        //Si exsite devolvemos http status 409(ConflictoException)

        return entrenadorRepository.save(entrenador);

    }

    public Entrenador actualizar(Long id, EntrenadorRequest entrenadorRequest) {
        //Compruebo si existe un entrenador con dicho ID.
        //Si existe me devuelve la entidad del entrenador en cuestion.
        Entrenador entrenador = findById(id);

        // Actualizar los campos pertinentes con los nuevos datos que vienen en el DTO
        entrenador.setNombre(entrenadorRequest.nombre().trim());
        entrenador.setCiudad(entrenadorRequest.ciudad().trim());

        //Salvar en BD
        return entrenadorRepository.save(entrenador);

    }

    public void eliminar(Long id) {
        //Mejor revisar primero en la BD si existe el entrenador y borras por si no existe
        Entrenador entrenador = findById(id);

        //Regla de Negocio: Si el entrenador tiene pokemon capturados, devolver error
            if(pokemonRepository.existsByEntrenadorId(id)){
                throw new ConflictoException("No se puede eliminar el entrenador  "+ entrenador.getNombre()+": todavia tiene Pokemon. Liberalos  o intercambialos/ceder antes");
            }

        entrenadorRepository.delete(entrenador);

        //entrenadorRepository.deleteById(id); //Si borramos por ID sin comprobar si existe...

    }
}
