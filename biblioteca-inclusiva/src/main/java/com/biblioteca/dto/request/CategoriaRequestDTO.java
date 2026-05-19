package com.biblioteca.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoriaRequestDTO {

    @NotBlank(message = "A categoria é obrigatório")
    @Column(unique = true)
    private String nome;

    @Size(max = 200, message = "A descrição deve ter no máximo 200 caracteres")
    private String descricao;
}
