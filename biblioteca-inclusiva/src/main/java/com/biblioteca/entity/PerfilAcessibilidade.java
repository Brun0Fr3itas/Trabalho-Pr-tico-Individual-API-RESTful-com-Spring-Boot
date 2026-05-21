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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isBraille() {
        return braille;
    }

    public void setBraille(boolean braille) {
        this.braille = braille;
    }

    public boolean isAudioLivro() {
        return audioLivro;
    }

    public void setAudioLivro(boolean audioLivro) {
        this.audioLivro = audioLivro;
    }

    public boolean isFonteGrande() {
        return fonteGrande;
    }

    public void setFonteGrande(boolean fonteGrande) {
        this.fonteGrande = fonteGrande;
    }

    public boolean isLibras() {
        return libras;
    }

    public void setLibras(boolean libras) {
        this.libras = libras;
    }

    public String getOutrasNecessidades() {
        return outrasNecessidades;
    }

    public void setOutrasNecessidades(String outrasNecessidades) {
        this.outrasNecessidades = outrasNecessidades;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
