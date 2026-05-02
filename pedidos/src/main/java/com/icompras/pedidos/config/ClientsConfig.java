package config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@Configuration
@EnableFeignClients(basePackages = "com.icompras.pedidos.client;")
public class ClientsConfig {
}
