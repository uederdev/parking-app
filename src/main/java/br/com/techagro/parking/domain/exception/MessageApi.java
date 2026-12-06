package br.com.techagro.parking.domain.exception;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;
import java.util.HashMap;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageApi {

    private String message;
    private Integer codeError;
    private String messageError;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime timestamp;
    private String path;
    private String method;
    private HashMap<String, String> errors;

    public MessageApi(HttpServletRequest request, BindingResult result, String message, HttpStatus status) {
        this.message = message;
        this.codeError = status.value();
        this.messageError = status.getReasonPhrase();
        this.timestamp = LocalDateTime.now();
        this.path = request.getRequestURI();
        this.method = request.getMethod();
        addErrors(result);
    }

    public MessageApi(HttpServletRequest request, String message, HttpStatus status) {
        this.message = message;
        this.codeError = status.value();
        this.messageError = status.getReasonPhrase();
        this.timestamp = LocalDateTime.now();
        this.path = request.getRequestURI();
        this.method = request.getMethod();
    }
    private void addErrors(BindingResult result) {
        if (result != null){
            this.errors = new HashMap<>();
            result.getFieldErrors().forEach(error -> {
                this.errors.put(error.getField(), error.getDefaultMessage());
            });
        }
    }

}
