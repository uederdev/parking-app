package br.com.techagro.parking.mapper;

import br.com.techagro.parking.domain.dto.UsuarioCreateDTO;
import br.com.techagro.parking.domain.dto.UsuarioResponseDTO;
import br.com.techagro.parking.domain.entity.Usuario;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;

import java.util.List;

public class UsuarioMapper {

    public static UsuarioCreateDTO toCreateDTO(Usuario usuario) {
        return new ModelMapper().map(usuario, UsuarioCreateDTO.class);
    }

    public static UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        String role = usuario.getRole().name().substring("ROLE_".length());
        PropertyMap<Usuario, UsuarioResponseDTO> props = new PropertyMap<>() {
            @Override
            protected void configure() {
                map().setRole(role);
            }
        };
        ModelMapper mapper = new ModelMapper();
        mapper.addMappings(props);
        return mapper.map(usuario, UsuarioResponseDTO.class);
    }

    public static List<UsuarioResponseDTO> toListReponseDTO(List<Usuario> usuarios) {
        return usuarios.stream().map(UsuarioMapper::toResponseDTO).toList();
    }

    public static Usuario createToModel(UsuarioCreateDTO model) {
        return new ModelMapper().map(model, Usuario.class);
    }
}
