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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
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
}
