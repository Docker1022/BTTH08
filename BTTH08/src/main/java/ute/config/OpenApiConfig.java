package ute.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
    info = @Info(
        title = "UTE Demo API",
        version = "v1",
        description = "API tài liệu demo cho Category",
        contact = @Contact(name = "Trương Tấn Sang", email = "sang@example.com")
    ),
    servers = {
        @Server(url = "http://localhost:8088", description = "Local")
    }
)
@Configuration
public class OpenApiConfig {}
