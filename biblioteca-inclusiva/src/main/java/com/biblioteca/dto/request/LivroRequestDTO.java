package com.biblioteca.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class LivroRequestDTO {

    @NotBlank(message = "O Título é obrigatório")
    private String titulo;

    @NotBlank(message = "O autor é obrigatório")
    private String autor;

    @Column(unique = true)
    private String isbn;

    @Positive
    private Integer anoPublicacao;

    private Integer quantidadeExemplares = 1;

    private List<Long> categoriasIds;
}
