package br.com.techagro.parking.exception;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ObjectNotFoundException extends RuntimeException{

    private static final Logger log = LoggerFactory.getLogger(ObjectNotFoundException.class);

    public ObjectNotFoundException() {
        super("Registro não encontrado.");
        log.error("Registro não encontrado.");
    }

    public ObjectNotFoundException(String message) {
        super(message);
        log.error("{}", message);
    }
}
