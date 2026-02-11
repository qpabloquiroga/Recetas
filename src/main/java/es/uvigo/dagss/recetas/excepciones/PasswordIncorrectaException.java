package es.uvigo.dagss.recetas.excepciones;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class PasswordIncorrectaException extends RuntimeException {
    public PasswordIncorrectaException(String mensaje) {
        super(mensaje);
    }
}