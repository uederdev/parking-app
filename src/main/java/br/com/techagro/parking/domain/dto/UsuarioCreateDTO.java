package br.com.techagro.parking.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Dados para cadastrar um usuário")
public class UsuarioCreateDTO {

    @NotBlank
    @Size(min = 3)
    @Email
    @Schema(description = "E-mail único do usuário", example = "ana@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String username;
    @NotBlank
    @Size(min = 6, message = "A senha deve ter no mínimo {min} caracteres.")
    @Schema(description = "Senha com pelo menos 6 caracteres", example = "senha123", requiredMode = Schema.RequiredMode.REQUIRED, format = "password")
    private String password;

}
