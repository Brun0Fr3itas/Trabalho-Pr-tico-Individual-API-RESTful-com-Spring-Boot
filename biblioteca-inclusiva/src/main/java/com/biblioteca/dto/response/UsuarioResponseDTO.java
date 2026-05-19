package com.biblioteca.dto.response;

import java.time.LocalDate;

public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private String telefone;

    private boolean braille;
    private boolean audioLivro;
    private boolean fonteGrande;
    private boolean libras;
    private String outrasNecessidades;
}
