package com.biblioteca.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "perfis_acessibilidade")
public class PerfilAcessibilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean braille;

    private boolean audioLivro;

    private boolean fonteGrande;

    private boolean libras;

    @Size(max = 200, message = "As outras necessidades deve ter no máximo 200 caracteres")
    private String outrasNecessidades;

    @OneToOne(mappedBy = "perfilAcessibilidade")
    @JsonBackReference
    private Usuario usuario;
}
