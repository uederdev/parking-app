package br.com.techagro.parking.domain.service;

import br.com.techagro.parking.domain.entity.Usuario;

import java.util.List;
import java.util.UUID;

public interface UsuarioService {

    Usuario create(Usuario model);

    Usuario findById(UUID id);

    Usuario updatePassword(UUID id, String password, String newPassword, String confirmPassword);

    List<Usuario> findAll();
}
