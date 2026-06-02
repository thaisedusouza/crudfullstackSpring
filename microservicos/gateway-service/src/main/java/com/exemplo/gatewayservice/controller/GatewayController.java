package com.exemplo.gatewayservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/matriculas")
    public ResponseEntity<String> redirecionarMatriculas() {
        String url = "http://localhost:8081/api/matriculas";
        return restTemplate.getForEntity(url, String.class);
    }

    @GetMapping("/pessoas")
    public ResponseEntity<String> redirecionarPessoas() {
        String url = "http://localhost:8082/api/pessoas";
        return restTemplate.getForEntity(url, String.class);
    }

    // Rota para testar os cursos direto pelo gateway se quiser
    @GetMapping("/cursos")
    public ResponseEntity<String> redirecionarCursos() {
        String url = "http://localhost:8083/api/cursos";
        return restTemplate.getForEntity(url, String.class);
    }

    @GetMapping("/matriculas/detalhada")
    public ResponseEntity<List<MatriculaDetalhadaDTO>> buscarMatriculasDetalhadas() {
        try {
            String matriculasJson = restTemplate.getForObject("http://localhost:8081/api/matriculas", String.class);
            JsonNode matriculasArray = objectMapper.readTree(matriculasJson);
            
            List<MatriculaDetalhadaDTO> listaDetalhada = new ArrayList<>();

            for (JsonNode matNode : matriculasArray) {
                MatriculaDetalhadaDTO dto = new MatriculaDetalhadaDTO();
                dto.setId(matNode.get("id").asLong());
                
                Long pId = matNode.get("pessoaId").asLong();
                Long cId = matNode.get("cursoId").asLong();
                
                dto.setPessoaId(pId);
                dto.setCursoId(cId);
                dto.setDataMatricula(matNode.get("dataMatricula").asText());
                dto.setAtivo(matNode.get("ativo").asBoolean());

                // 1. Busca o Nome da Pessoa (Porta 8082)
                try {
                    String pessoaJson = restTemplate.getForObject("http://localhost:8082/api/pessoas/" + pId, String.class);
                    JsonNode pessoaNode = objectMapper.readTree(pessoaJson);
                    dto.setNomePessoa(pessoaNode != null && pessoaNode.has("nome") ? pessoaNode.get("nome").asText() : "Sem Nome");
                } catch (Exception e) {
                    dto.setNomePessoa("Pessoa Não Cadastrada (ID: " + pId + ")");
                }

                // 2. BUSCA O NOME DO CURSO (Porta 8083) - NOVO BLOCO!
                try {
                    String cursoJson = restTemplate.getForObject("http://localhost:8083/api/cursos/" + cId, String.class);
                    JsonNode cursoNode = objectMapper.readTree(cursoJson);
                    dto.setNomeCurso(cursoNode != null && cursoNode.has("nome") ? cursoNode.get("nome").asText() : "Sem Nome Curso");
                } catch (Exception e) {
                    dto.setNomeCurso("Curso Não Cadastrado (ID: " + cId + ")");
                }

                listaDetalhada.add(dto);
            }

            return ResponseEntity.ok(listaDetalhada);

        } catch (Exception e) {
            List<MatriculaDetalhadaDTO> erroLista = new ArrayList<>();
            return ResponseEntity.internalServerError().body(erroLista);
        }
    }
}