package com.biblioteca.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class EmprestimoRequestDTO {

    @NotNull(message = "ID do usuário é obrigátório")
    @Positive(message = "ID do usuário deve ser positivo")
    private Long usuarioId;

    @NotNull(message = "ID do livro é obrigatório")
    @Positive(message = "Id do livro deve ser positivo")
    private Long livroId;

    private LocalDate dataDevolucaoPrevista;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getLivroId() {
        return livroId;
    }

    public void setLivroId(Long livroId) {
        this.livroId = livroId;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
}
