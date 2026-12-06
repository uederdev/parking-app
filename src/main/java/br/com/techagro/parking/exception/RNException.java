package br.com.techagro.parking.exception;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RNException extends RuntimeException{

    private static final Logger log = LoggerFactory.getLogger(RNException.class);

    public RNException(String message) {
        super(message);
        log.warn("Erro na regra de negócio. {}", message);
    }
}
