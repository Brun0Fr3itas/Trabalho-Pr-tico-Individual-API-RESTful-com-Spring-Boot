package com.biblioteca.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A categoria é obrigatório")
    @Column(unique = true)
    private String nome;

    private String descricao;

    @ManyToMany(mappedBy = "categorias")
    @JsonBackReference
    private List<Livro> livros = new ArrayList<>();
}
