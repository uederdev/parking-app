package br.com.techagro.parking.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados para alteração de senha")
public class UsuarioPasswordDTO {

    @NotBlank
    @Size(min = 6, message = "A senha deve ter no mínimo {min} caracteres.")
    @Schema(description = "Senha atual", example = "senha123", format = "password")
    private String actualPassword;
    @NotBlank
    @Size(min = 6, message = "A senha deve ter no mínimo {min} caracteres.")
    @Schema(description = "Nova senha, diferente da atual", example = "novaSenha123", format = "password")
    private String newPassword;
    @NotBlank
    @Size(min = 6, message = "A senha deve ter no mínimo {min} caracteres.")
    @Schema(description = "Confirmação da nova senha", example = "novaSenha123", format = "password")
    private String confirmPassword;
}
