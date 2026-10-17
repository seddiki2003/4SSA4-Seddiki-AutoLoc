package tn.esprit.tic.ssa.autoloc.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AutoLoc REST API")
                        .version("1.0.0")
                        .description("Documentation interactive de l'API de gestion de location de véhicules AutoLoc")
                        .contact(new Contact().name("Équipe AutoLoc").email("contact@autoloc.tn")));
    }
}
