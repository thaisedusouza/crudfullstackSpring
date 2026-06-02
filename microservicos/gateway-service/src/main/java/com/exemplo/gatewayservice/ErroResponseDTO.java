package com.exemplo.gatewayservice;

import java.time.LocalDateTime;

public class ErroResponseDTO {
    private int status;
    private String mensagem;
    private LocalDateTime timestamp;

    public ErroResponseDTO(int status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
        this.timestamp = LocalDateTime.now();
    }

    // Getters e Setters
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMensagem() { return mensagem; }
    public void setString(String mensagem) { this.mensagem = mensagem; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}