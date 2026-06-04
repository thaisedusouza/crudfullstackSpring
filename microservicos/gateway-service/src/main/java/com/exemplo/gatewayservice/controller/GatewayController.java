package com.exemplo.gatewayservice.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Pessoa Service
    @GetMapping("/pessoas")
    public ResponseEntity<String> redirecionarPessoas() {
        return restTemplate.getForEntity(
                "http://pessoa-service:8081/api/pessoas",
                String.class
        );
    }

    // Curso Service
    @GetMapping("/cursos")
    public ResponseEntity<String> redirecionarCursos() {
        return restTemplate.getForEntity(
                "http://curso-service:8082/api/cursos",
                String.class
        );
    }

    // Matricula Service
    @GetMapping("/matriculas")
    public ResponseEntity<String> redirecionarMatriculas() {
        return restTemplate.getForEntity(
                "http://matricula-service:8083/api/matriculas",
                String.class
        );
    }

    @GetMapping("/matriculas/detalhada")
    public ResponseEntity<List<MatriculaDetalhadaDTO>> buscarMatriculasDetalhadas() {

        try {

            String matriculasJson = restTemplate.getForObject(
                    "http://matricula-service:8083/api/matriculas",
                    String.class
            );

            JsonNode matriculasArray = objectMapper.readTree(matriculasJson);

            List<MatriculaDetalhadaDTO> listaDetalhada = new ArrayList<>();

            for (JsonNode matNode : matriculasArray) {

                MatriculaDetalhadaDTO dto = new MatriculaDetalhadaDTO();

                dto.setId(matNode.get("id").asLong());

                Long pessoaId = matNode.get("pessoaId").asLong();
                Long cursoId = matNode.get("cursoId").asLong();

                dto.setPessoaId(pessoaId);
                dto.setCursoId(cursoId);

                if (matNode.has("dataMatricula")) {
                    dto.setDataMatricula(matNode.get("dataMatricula").asText());
                }

                if (matNode.has("ativo")) {
                    dto.setAtivo(matNode.get("ativo").asBoolean());
                }

                // Busca Pessoa
                try {
                    String pessoaJson = restTemplate.getForObject(
                            "http://pessoa-service:8081/api/pessoas/" + pessoaId,
                            String.class
                    );

                    JsonNode pessoaNode = objectMapper.readTree(pessoaJson);

                    dto.setNomePessoa(
                            pessoaNode.has("nome")
                                    ? pessoaNode.get("nome").asText()
                                    : "Pessoa sem nome"
                    );

                } catch (Exception e) {
                    dto.setNomePessoa("Pessoa não encontrada");
                }

                // Busca Curso
                try {
                    String cursoJson = restTemplate.getForObject(
                            "http://curso-service:8082/api/cursos/" + cursoId,
                            String.class
                    );

                    JsonNode cursoNode = objectMapper.readTree(cursoJson);

                    dto.setNomeCurso(
                            cursoNode.has("nome")
                                    ? cursoNode.get("nome").asText()
                                    : "Curso sem nome"
                    );

                } catch (Exception e) {
                    dto.setNomeCurso("Curso não encontrado");
                }

                listaDetalhada.add(dto);
            }

            return ResponseEntity.ok(listaDetalhada);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(new ArrayList<>());
        }
    }
}