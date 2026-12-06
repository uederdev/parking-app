package br.com.techagro.parking.domain.service;


import br.com.techagro.parking.domain.dto.UsuarioPasswordDTO;
import br.com.techagro.parking.domain.entity.Usuario;
import br.com.techagro.parking.domain.repository.UsuarioRepository;
import br.com.techagro.parking.exception.ObjectNotFoundException;
import br.com.techagro.parking.mapper.UsuarioMapper;
import br.com.techagro.parking.validator.usuario.UsuarioCreateValidator;
import br.com.techagro.parking.validator.usuario.UsuarioUpdatePasswordValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
@Service
public class UsuarioServiceImpl implements UsuarioService{

    private final UsuarioRepository repository;
    private final UsuarioCreateValidator createValidator;
    private final UsuarioUpdatePasswordValidator updatePasswordValidator;

    @Transactional
    @Override
    public Usuario create(Usuario model) {
        createValidator.validate(UsuarioMapper.toCreateDTO(model));
        return repository.save(model);
    }

    @Transactional(readOnly = true)
    @Override
    public Usuario findById(UUID id) {
        return buscarPorId(id);
    }

    @Transactional
    @Override
    public Usuario updatePassword(UUID id, String password, String newPassword, String confirmPassword) {
        UsuarioPasswordDTO passwordDTO = new UsuarioPasswordDTO(password, newPassword, confirmPassword);
        updatePasswordValidator.validate(passwordDTO, id);

        Usuario usuario = buscarPorId(id);
        usuario.setPassword(newPassword);
        return usuario;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Usuario> findAll() {
        return repository.findAll();
    }

    private Usuario buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Usuário não encontrado"));
    }
}
