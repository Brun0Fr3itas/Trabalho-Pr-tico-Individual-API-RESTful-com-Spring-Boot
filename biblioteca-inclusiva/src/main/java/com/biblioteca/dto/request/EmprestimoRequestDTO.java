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
}
