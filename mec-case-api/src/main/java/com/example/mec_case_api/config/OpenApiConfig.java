package com.example.mec_case_api.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI medCaseOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Med Case API")
                        .description("Spring Boot REST API for managing patient records")
                        .version("1.0.0"));
    }
}
