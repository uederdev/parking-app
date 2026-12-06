package br.com.techagro.parking.controller;

import br.com.techagro.parking.domain.dto.UsuarioCreateDTO;
import br.com.techagro.parking.domain.dto.UsuarioPasswordDTO;
import br.com.techagro.parking.domain.dto.UsuarioResponseDTO;
import br.com.techagro.parking.domain.entity.Usuario;
import br.com.techagro.parking.domain.service.UsuarioService;
import br.com.techagro.parking.mapper.UsuarioMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> findAll(){
        var usuarios = UsuarioMapper.toListReponseDTO(service.findAll());
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> create(@Valid @RequestBody UsuarioCreateDTO model){
        var usuario = service.create(UsuarioMapper.createToModel(model));
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/api/v1/usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(UsuarioMapper.toResponseDTO(usuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> findById(@PathVariable UUID id){
        var dto = UsuarioMapper.toResponseDTO(service.findById(id));
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> updatePassword(@PathVariable UUID id, @RequestBody UsuarioPasswordDTO model){
        var usuario = service.updatePassword(id, model.getActualPassword(), model.getNewPassword(), model.getConfirmPassword());
        return ResponseEntity.ok().body(UsuarioMapper.toResponseDTO(usuario));
    }
}
