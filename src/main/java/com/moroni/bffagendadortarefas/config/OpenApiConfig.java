package com.moroni.bffagendadortarefas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

/**
 * Documentação OpenAPI 3 do BFF. A UI fica em /swagger-ui.html e o contrato em /v3/api-docs.
 * O esquema "bearerAuth" permite colar o token do /usuario/login e testar as rotas protegidas.
 */
@OpenAPIDefinition(
        info = @Info(
                title = "BFF - Agendador de Tarefas",
                version = "1.0",
                description = "Ponto único de entrada do ecossistema: encaminha as chamadas para os "
                        + "microsserviços de usuário e de agendamento de tarefas, repassando o JWT."),
        servers = @Server(url = "/", description = "Servidor atual"))
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Cole o valor retornado por POST /usuario/login (com ou sem o prefixo 'Bearer ').")
public class OpenApiConfig {
}
