package com.biblioteca.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class UsuarioRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email deve ser válido")
    @Column(unique = true)
    private String email;

    private LocalDate dataNascimento;

    private String telefone;

    private boolean braille;

    private boolean audioLivro;

    private boolean fonteGrande;

    private boolean libras;

    @Size(max = 200, message = "As outras necessidades deve ter no máximo 200 caracteres")
    private String outrasNecessidades;
}
