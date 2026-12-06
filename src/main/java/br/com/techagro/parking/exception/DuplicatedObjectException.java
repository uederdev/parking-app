package br.com.techagro.parking.exception;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DuplicatedObjectException extends RuntimeException{

    private static final Logger log = LoggerFactory.getLogger(DuplicatedObjectException.class);

    public DuplicatedObjectException() {
        super("Registro duplicado.");
        log.warn("Registro duplicado.");
    }

    public DuplicatedObjectException(String message) {
        super("Registro duplicado. " + message);
        log.warn("Registro duplicado. {}", message);
    }
}
