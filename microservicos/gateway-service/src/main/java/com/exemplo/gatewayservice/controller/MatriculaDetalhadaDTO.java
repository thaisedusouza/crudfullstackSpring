package com.exemplo.gatewayservice.controller;

public class MatriculaDetalhadaDTO {
    private Long id;
    private Long pessoaId;
    private String nomePessoa;
    private Long cursoId;
    private String nomeCurso; 
    private String dataMatricula;
    private boolean ativo;

    public MatriculaDetalhadaDTO() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPessoaId() { return pessoaId; }
    public void setPessoaId(Long pessoaId) { this.pessoaId = pessoaId; }

    public String getNomePessoa() { return nomePessoa; }
    public void setNomePessoa(String nomePessoa) { this.nomePessoa = nomePessoa; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getNomeCurso() { return nomeCurso; } // ◄ NOVO GETTER
    public void setNomeCurso(String nomeCurso) { this.nomeCurso = nomeCurso; } // ◄ NOVO SETTER

    public String getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(String dataMatricula) { this.dataMatricula = dataMatricula; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}