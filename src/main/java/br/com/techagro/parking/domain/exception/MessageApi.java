package br.com.techagro.parking.domain.exception;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Detalhes de uma resposta de erro")
public class MessageApi implements Serializable {

    @Schema(description = "Descrição do erro", example = "Usuário não encontrado")
    private String message;
    @Schema(description = "Código HTTP", example = "404")
    private Integer status;
    @Schema(description = "Descrição do código HTTP", example = "Not Found")
    private String messageError;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Schema(description = "Data e hora do erro", example = "06/12/2026 15:30:00", type = "string")
    private LocalDateTime timestamp;
    @Schema(description = "Caminho solicitado", example = "/api/v1/usuarios/123e4567-e89b-12d3-a456-426614174000")
    private String path;
    @Schema(description = "Método HTTP", example = "GET")
    private String method;
    @Schema(description = "Erros por campo, presente em falhas de validação")
    private HashMap<String, String> errors;

    public MessageApi(HttpServletRequest request, BindingResult result, String message, HttpStatus status) {
        this.message = message;
        this.status = status.value();
        this.messageError = status.getReasonPhrase();
        this.timestamp = LocalDateTime.now();
        this.path = request.getRequestURI();
        this.method = request.getMethod();
        addErrors(result);
    }

    public MessageApi(HttpServletRequest request, String message, HttpStatus status) {
        this.message = message;
        this.status = status.value();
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
