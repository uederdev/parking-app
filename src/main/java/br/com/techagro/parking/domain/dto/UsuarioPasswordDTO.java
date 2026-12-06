package br.com.techagro.parking.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioPasswordDTO {

    private String actualPassword;
    private String newPassword;
    private String confirmPassword;
}
