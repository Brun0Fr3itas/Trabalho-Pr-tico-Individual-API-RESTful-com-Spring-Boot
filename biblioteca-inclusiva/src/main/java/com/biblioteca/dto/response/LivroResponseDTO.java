package com.biblioteca.dto.response;

import java.util.List;

public class LivroResponseDTO {

    private Long id;
    private String titulo;
    private String isbn;
    private Integer anoPublicacao;
    private boolean disponivel;
    private Integer quantidadeExemplares;
    private List<CategoriaResponseDTO> categorias;
}
