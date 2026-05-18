package com.biblioteca.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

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

    private String outrasNecessidades;

    @OneToOne(mappedBy = "perfilAcessibilidade")
    @JsonBackReference
    private Usuario usuario;
}
