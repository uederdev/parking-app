package br.com.techagro.parking.validator.usuario;

import br.com.techagro.parking.domain.dto.UsuarioPasswordDTO;
import br.com.techagro.parking.domain.repository.UsuarioRepository;
import br.com.techagro.parking.exception.ObjectNotFoundException;
import br.com.techagro.parking.exception.RNException;
import br.com.techagro.parking.validator.IModelUpdateValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@RequiredArgsConstructor
@Component
public class UsuarioUpdatePasswordValidator implements IModelUpdateValidator<UsuarioPasswordDTO> {

    private final UsuarioRepository repository;

    @Override
    public void validate(UsuarioPasswordDTO model, UUID uuid) {
        var usuario = repository.findById(uuid);
        if (usuario.isEmpty()){
            throw new ObjectNotFoundException("Usuário não encontrado: " + uuid);
        }

        if(!model.getNewPassword().equalsIgnoreCase(model.getConfirmPassword())){
            throw new RNException("As senhas e confirmação não são iguais");
        }

        if(!model.getActualPassword().equalsIgnoreCase(usuario.get().getPassword())){
            throw new RNException("A senha atual não confere");
        }

        if(model.getNewPassword().equalsIgnoreCase(model.getActualPassword())){
            throw new RNException("A nova senha não pode ser igual a senha atual.");
        }
    }
}
