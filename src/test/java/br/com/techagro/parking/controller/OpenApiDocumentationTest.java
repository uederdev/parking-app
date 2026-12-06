package br.com.techagro.parking.controller;

import br.com.techagro.parking.config.OpenApiConfig;
import br.com.techagro.parking.domain.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springdoc.core.configuration.SpringDocConfiguration;
import org.springdoc.core.properties.SpringDocConfigProperties;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiOAuthProperties;
import org.springdoc.webmvc.core.configuration.SpringDocWebMvcConfiguration;
import org.springdoc.webmvc.ui.SwaggerConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class)
@ImportAutoConfiguration({SpringDocConfigProperties.class, SpringDocConfiguration.class, SpringDocWebMvcConfiguration.class, SwaggerConfig.class})
@Import({OpenApiConfig.class, OpenApiDocumentationTest.SwaggerProperties.class})
class OpenApiDocumentationTest {

    @TestConfiguration
    @EnableConfigurationProperties({SwaggerUiConfigProperties.class, SwaggerUiOAuthProperties.class})
    static class SwaggerProperties {
    }

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService usuarioService;

    @Test
    void exposesDocumentedUserOperations() throws Exception {
        mockMvc.perform(get("/docs-park"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Parking API"))
                .andExpect(jsonPath("$.info.version").value("v1"))
                .andExpect(jsonPath("$.info.description").value("API de gerenciamento de estacionamento, com operações para cadastro, consulta e alteração de senha de usuários."))
                .andExpect(jsonPath("$.info.contact.name").value("uederdev"))
                .andExpect(jsonPath("$.info.contact.url").value("https://github.com/uederdev/parking-app"))
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].get.responses['200']").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].post.responses['201']").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].post.responses['409']").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].get.responses['404']").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].patch.responses['400']").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].patch.responses['400'].content['application/json'].example.message").value("A senha atual não confere"))
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].get.parameters[0].example").value("123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(jsonPath("$.components.schemas.UsuarioCreateDTO.properties.username.example").value("ana@example.com"))
                .andExpect(jsonPath("$.components.schemas.UsuarioPasswordDTO.properties.newPassword.example").value("novaSenha123"))
                .andExpect(jsonPath("$.components.schemas.UsuarioResponseDTO.properties.role.example").value("ROLE_USER"))
                .andExpect(jsonPath("$.components.schemas.MessageApi.properties.codeError.example").value(404));
    }

    @Test
    void documentsJsonMediaTypes() throws Exception {
        mockMvc.perform(get("/docs-park"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].get.responses['200'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].post.requestBody.content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].post.responses['201'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].post.responses['400'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios'].post.responses['409'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].get.responses['200'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].get.responses['404'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].patch.requestBody.content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].patch.responses['200'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].patch.responses['400'].content['application/json'].schema").exists())
                .andExpect(jsonPath("$.paths['/api/v1/usuarios/{id}'].patch.responses['404'].content['application/json'].schema").exists());
    }

    @Test
    void exposesSwaggerUi() throws Exception {
        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk());
    }
}