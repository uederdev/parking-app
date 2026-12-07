package br.com.techagro.parking;

import br.com.techagro.parking.domain.dto.UsuarioCreateDTO;
import br.com.techagro.parking.domain.dto.UsuarioResponseDTO;
import br.com.techagro.parking.domain.exception.MessageApi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = ParkingApiApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql(scripts = "/sql/usuarios/usuarios-insert.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/sql/usuarios/usuarios-delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
public class UsuarioIT {

    @LocalServerPort
    private int port;

    WebTestClient testClient;

    @BeforeEach
    public void init(){
        this.testClient = WebTestClient
                .bindToServer()
                .baseUrl("http://localhost:" + port)
                .build();
    }

    @Test
    @DisplayName("Deve retornar cadastro de usuario valido - HTTP 201")
    public void deveRetornarCadastroUsuarioValido() {
        UsuarioResponseDTO responseDTO = testClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new UsuarioCreateDTO("uedercosta@gmail.com", "123456"))
                .exchange()
                .expectStatus().isCreated()
                .expectBody(UsuarioResponseDTO.class)
                .returnResult().getResponseBody();

        assertThat(responseDTO).isNotNull();
        assertThat(responseDTO.getId()).isNotNull();
        assertThat(responseDTO.getUsername()).isEqualTo("uedercosta@gmail.com");
        assertThat(responseDTO.getRole()).isEqualTo("USER");
    }

    @Test
    @DisplayName("Deve retornar erro BAD_REQUEST para campos vazios - HTTP 400")
    public void deveGerarErro400PorEstarComUsernameVazio() {
        MessageApi messageApi = testClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new UsuarioCreateDTO("", "123456"))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody(MessageApi.class)
                .returnResult().getResponseBody();

        assertThat(messageApi).isNotNull();
        assertThat(messageApi.getStatus()).isEqualTo(400);
        assertThat(messageApi.getPath()).isEqualTo("/api/v1/usuarios");
        assertThat(messageApi.getMethod()).isEqualTo("POST");
        assertThat(messageApi.getErrors()).containsKey("username");

        MessageApi erroSenhaCurta = testClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new UsuarioCreateDTO("teste@mail.com", "123"))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody(MessageApi.class)
                .returnResult().getResponseBody();

        assertThat(erroSenhaCurta).isNotNull();
        assertThat(erroSenhaCurta.getStatus()).isEqualTo(400);
        assertThat(erroSenhaCurta.getPath()).isEqualTo("/api/v1/usuarios");
        assertThat(erroSenhaCurta.getErrors()).containsKey("password");
    }

    @Test
    @DisplayName("Deve retornar erro CONFLICT para e-mail existente - HTTP 409")
    public void deveGerarUmErroUsuarioDuplicadoPorUsernameJaExistente() {
        MessageApi messageApi = testClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new UsuarioCreateDTO("usuario1@gmail.com", "123456"))
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.CONFLICT)
                .expectBody(MessageApi.class)
                .returnResult().getResponseBody();

        assertThat(messageApi).isNotNull();
        assertThat(messageApi.getStatus()).isEqualTo(409);
        assertThat(messageApi.getTimestamp()).isNotNull();
    }

    @Test
    @DisplayName("Deve retornar o usuário buscado pelo ID - HTTP 200")
    public void deveRetornarOUsuarioBuscadoPorIdStatus200() {
        UsuarioResponseDTO userDTO = testClient.get()
                .uri("/api/v1/usuarios/5da554fc-90b1-4677-b426-86240ed56669")
                .exchange()
                .expectStatus().isOk()
                .expectBody(UsuarioResponseDTO.class)
                .returnResult().getResponseBody();

        assertThat(userDTO).isNotNull();
        assertThat(userDTO.getUsername()).isEqualTo("usuario1@gmail.com");
        assertThat(userDTO.getRole()).isEqualTo("USER");
    }

    @Test
    @DisplayName("Deve retornar o erro NOT_FOUND ao buscar usuário pelo ID - HTTP 404")
    public void deveRetornarOErro404AoBuscarUsuarioPorId() {
        MessageApi erro404 = testClient.get()
                .uri("/api/v1/usuarios/5da554fc-90b1-4677-b426-86240ed56661")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody(MessageApi.class)
                .returnResult().getResponseBody();

        assertThat(erro404).isNotNull();
        assertThat(erro404.getStatus()).isEqualTo(404);
        assertThat(erro404.getMessage()).isEqualTo("Usuário não encontrado");
    }
    
    @Test
    @DisplayName("Deve retornar a lista de usuários - HTTP 200")
    public void deveRetornarAListaUsuariosStatus200() {
        List<UsuarioResponseDTO> responseDTO = testClient.get()
                .uri("/api/v1/usuarios")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(UsuarioResponseDTO.class)
                .returnResult().getResponseBody();

        assertThat(responseDTO).isNotNull();
        assertThat(responseDTO).hasSize(5);
        assertThat(responseDTO.get(3).getUsername()).isEqualTo("maria@gmail.com");
    }
}
