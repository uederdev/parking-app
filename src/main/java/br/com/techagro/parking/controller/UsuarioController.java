package br.com.techagro.parking.controller;

import br.com.techagro.parking.domain.dto.UsuarioCreateDTO;
import br.com.techagro.parking.domain.dto.UsuarioPasswordDTO;
import br.com.techagro.parking.domain.dto.UsuarioResponseDTO;
import br.com.techagro.parking.domain.exception.MessageApi;
import br.com.techagro.parking.domain.service.UsuarioService;
import br.com.techagro.parking.mapper.UsuarioMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/api/v1/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Usuários", description = "Operações de gerenciamento de usuários")
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping
    @Operation(summary = "Listar usuários", description = "Retorna todos os usuários cadastrados; uma lista vazia é retornada quando não há usuários.", responses = {
            @ApiResponse(responseCode = "200", description = "Lista de usuários")
    })
    public ResponseEntity<List<UsuarioResponseDTO>> findAll(){
        var usuarios = UsuarioMapper.toListReponseDTO(service.findAll());
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Cadastrar usuário", description = "Cadastra um usuário com e-mail único e senha de pelo menos 6 caracteres. O perfil inicial é ROLE_USER.", responses = {
            @ApiResponse(responseCode = "201", description = "Usuário criado", headers = @Header(name = "Location", description = "URI informada para o usuário criado", schema = @Schema(type = "string"))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MessageApi.class))),
            @ApiResponse(responseCode = "409", description = "Usuário já cadastrado", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MessageApi.class)))
    })
    public ResponseEntity<UsuarioResponseDTO> create(@Valid @RequestBody UsuarioCreateDTO model){
        var usuario = service.create(UsuarioMapper.createToModel(model));
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/api/v1/usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(UsuarioMapper.toResponseDTO(usuario));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuário por ID", description = "Consulta um usuário pelo identificador UUID.", responses = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MessageApi.class)))
    })
    public ResponseEntity<UsuarioResponseDTO> findById(@Parameter(description = "UUID do usuário", example = "123e4567-e89b-12d3-a456-426614174000") @PathVariable UUID id){
        var dto = UsuarioMapper.toResponseDTO(service.findById(id));
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Alterar senha do usuário", description = "A senha atual deve conferir, a nova senha deve ser diferente da atual e a confirmação deve coincidir. As comparações ignoram diferenças de maiúsculas e minúsculas. As restrições de tamanho do DTO não são validadas neste endpoint.", responses = {
            @ApiResponse(responseCode = "200", description = "Senha alterada"),
            @ApiResponse(responseCode = "400", description = "Senha atual incorreta, confirmação diferente, nova senha igual à atual ou JSON inválido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MessageApi.class), examples = @ExampleObject(value = "{\"message\":\"A senha atual não confere\",\"codeError\":400,\"messageError\":\"Bad Request\",\"timestamp\":\"06/12/2026 15:30:00\",\"path\":\"/api/v1/usuarios/123e4567-e89b-12d3-a456-426614174000\",\"method\":\"PATCH\"}"))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = MessageApi.class)))
    })
    public ResponseEntity<UsuarioResponseDTO> updatePassword(@Parameter(description = "UUID do usuário", example = "123e4567-e89b-12d3-a456-426614174000") @PathVariable UUID id, @RequestBody UsuarioPasswordDTO model){
        var usuario = service.updatePassword(id, model.getActualPassword(), model.getNewPassword(), model.getConfirmPassword());
        return ResponseEntity.ok().body(UsuarioMapper.toResponseDTO(usuario));
    }
}
