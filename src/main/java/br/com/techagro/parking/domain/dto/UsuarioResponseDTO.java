package br.com.techagro.parking.domain.dto;


import io.swagger.v3.oas.annotations.media.Schema;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Dados públicos do usuário; a senha não é retornada")
public class UsuarioResponseDTO {

    @Schema(description = "Identificador do usuário", example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID id;
    @Schema(description = "E-mail do usuário", example = "ana@example.com")
    private String username;
    @Schema(description = "Perfil do usuário", example = "ROLE_USER", allowableValues = {"ROLE_USER", "ROLE_ADMIN"})
    private String role;

}
