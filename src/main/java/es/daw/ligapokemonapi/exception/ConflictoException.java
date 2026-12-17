package es.daw.ligapokemonapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//409
@ResponseStatus(HttpStatus.CONFLICT)
public class ConflictoException extends RuntimeException {
    public ConflictoException(String message) {
        super(message);
    }
}
