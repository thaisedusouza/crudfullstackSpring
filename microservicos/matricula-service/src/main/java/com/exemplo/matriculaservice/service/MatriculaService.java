package com.exemplo.matriculaservice.service;

import com.exemplo.matriculaservice.model.Matricula;
import com.exemplo.matriculaservice.model.MatriculaDetalhadaDTO;
import com.exemplo.matriculaservice.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    public MatriculaService(MatriculaRepository repository) {
        this.repository = repository;
    }

    public MatriculaDetalhadaDTO buscarDetalhada(Long id) {
        Matricula matricula = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula nao encontrada: " + id));

        RestTemplate restTemplate = new RestTemplate();
        String nomePessoa = "Indisponivel";
        String nomeCurso = "Indisponivel";

        try {
            String urlPessoa = "http://localhost:8082/api/pessoas/" + matricula.getPessoaId();
            Map<?, ?> responsePessoa = restTemplate.getForObject(urlPessoa, Map.class);
            if (responsePessoa != null && responsePessoa.containsKey("nome")) {
                nomePessoa = (String) responsePessoa.get("nome");
            }
        } catch (Exception e) {
            nomePessoa = "Servico de Pessoas indisponivel";
        }

        try {
            String urlCurso = "http://localhost:8083/api/cursos/" + matricula.getCursoId();
            Map<?, ?> responseCurso = restTemplate.getForObject(urlCurso, Map.class);
            if (responseCurso != null && responseCurso.containsKey("nome")) {
                nomeCurso = (String) responseCurso.get("nome");
            }
        } catch (Exception e) {
            nomeCurso = "Servico de Cursos indisponivel";
        }

        return new MatriculaDetalhadaDTO(
                matricula.getId(),
                matricula.getPessoaId(),
                nomePessoa,
                matricula.getCursoId(),
                nomeCurso,
                matricula.getDataMatricula(),
                matricula.isAtivo()
        );
    }

    public List<Matricula> listarTodas() {
        return repository.findAll();
    }

    public Optional<Matricula> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Matricula> listarPorPessoa(Long pessoaId) {
        return repository.findByPessoaId(pessoaId);
    }

    public List<Matricula> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    public Matricula atualizar(Long id, Matricula dados) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula nao encontrada: " + id));
        existente.setPessoaId(dados.getPessoaId());
        existente.setCursoId(dados.getCursoId());
        existente.setDataMatricula(dados.getDataMatricula());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula nao encontrada: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}