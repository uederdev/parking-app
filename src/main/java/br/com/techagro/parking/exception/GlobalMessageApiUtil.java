package br.com.techagro.parking.exception;


import br.com.techagro.parking.domain.exception.MessageApi;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalMessageApiUtil {

    private static final Logger log = LoggerFactory.getLogger(GlobalMessageApiUtil.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageApi> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        MessageApi messageApi = new MessageApi(
                request, ex.getBindingResult(), "Erro ao validar dados.", status);
        log.error(ex.getMessage());
        return ResponseEntity.status(status).body(messageApi);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MessageApi> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        MessageApi messageApi = new MessageApi(
                request, "JSON inválido ou valor de enum não permitido.", status);
        log.warn("JSON inválido ou valor de enum não permitido.");
        return ResponseEntity.status(status).body(messageApi);
    }

    @ExceptionHandler(RNException.class)
    public ResponseEntity<MessageApi> handleRNException(RNException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        MessageApi messageApi = new MessageApi(request, ex.getMessage(), status);
        log.warn(ex.getMessage());
        return ResponseEntity.status(status).body(messageApi);
    }

    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<MessageApi> handleObjectNotFoundException(
            ObjectNotFoundException ex,HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        MessageApi messageApi = new MessageApi(request, ex.getMessage(), status);
        return ResponseEntity.status(status).body(messageApi);
    }

    @ExceptionHandler(DuplicatedObjectException.class)
    public ResponseEntity<MessageApi> handleDuplicatedObjectException(
            DuplicatedObjectException ex,HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.CONFLICT;
        MessageApi messageApi = new MessageApi(request, ex.getMessage(), status);
        return ResponseEntity.status(status).body(messageApi);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<MessageApi> handleNoResourceFoundException(
            NoResourceFoundException ex, HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        MessageApi messageApi = new MessageApi(request, ex.getMessage(), status);
        log.error("No resource found: {}", ex.getMessage());
        return ResponseEntity.status(status).body(messageApi);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageApi> handleException(Exception ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        MessageApi messageApi = new MessageApi(request, ex.getMessage(), status);
        log.error("Internal server error: {}", ex.getMessage());
        return ResponseEntity.status(status).body(messageApi);
    }
}
