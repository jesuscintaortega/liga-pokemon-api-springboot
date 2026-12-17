package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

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
        //No hay reglas de negocio
        return entrenadorRepository.save(entrenador);

    }

}
