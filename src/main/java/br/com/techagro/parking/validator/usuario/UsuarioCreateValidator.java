package br.com.techagro.parking.validator.usuario;

import br.com.techagro.parking.domain.dto.UsuarioCreateDTO;
import br.com.techagro.parking.domain.repository.UsuarioRepository;
import br.com.techagro.parking.exception.DuplicatedObjectException;
import br.com.techagro.parking.validator.IModelValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class UsuarioCreateValidator implements IModelValidator<UsuarioCreateDTO> {

    private final UsuarioRepository repository;

    @Override
    public void validate(UsuarioCreateDTO model) {
        if(model == null){
            throw new IllegalArgumentException("Usuário deve ser informado");
        }
        if(repository.findByUsername(model.getUsername()).isPresent()){
            throw new DuplicatedObjectException("Usuário já cadastrado");
        }
    }
}
