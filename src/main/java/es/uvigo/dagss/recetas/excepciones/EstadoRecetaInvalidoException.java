package es.uvigo.dagss.recetas.excepciones;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class EstadoRecetaInvalidoException extends RuntimeException {
    public EstadoRecetaInvalidoException(String mensaje) {
        super(mensaje);
    }
}