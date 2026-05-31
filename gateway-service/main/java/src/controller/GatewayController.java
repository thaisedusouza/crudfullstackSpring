package com.exemplo.gatewayservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    private final RestTemplate restTemplate = new RestTemplate();

    // Redireciona Porta 8080 -> Porta 8082 (Onde sua Matricula está rodando)
    @GetMapping("/matriculas")
    public ResponseEntity<String> redirecionarMatriculas() {
        return restTemplate.getForEntity("http://localhost:8082/api/matriculas", String.class);
    }

    // Redireciona Porta 8080 -> Porta 8082 (Caso queira testar a rota detalhada por aqui)
    @GetMapping("/matriculas/detalhada")
    public ResponseEntity<String> redirecionarDetalhada() {
        return restTemplate.getForEntity("http://localhost:8082/api/matriculas/1/detalhada", String.class);
    }
}
