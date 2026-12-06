package br.com.techagro.parking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI parkingOpenApi() {
        return new OpenAPI()
                .info(
                        new Info()
                            .title("Parking API")
                            .version("v1")
                            .description("API de gerenciamento de estacionamento, com operações para cadastro, consulta e alteração de senha de usuários.")
                            .contact(
                                    new Contact()
                                        .name("uederdev")
                                        .url("https://github.com/uederdev/parking-app")
                                        .email("uedercosta@gmail.com")
                            )
                );
    }
}