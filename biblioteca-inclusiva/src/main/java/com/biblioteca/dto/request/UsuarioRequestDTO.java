package com.biblioteca.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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

    @Pattern(
            regexp = "\\(\\d{2}\\)\\s\\d{4,5}-\\d{4}",
            message = "Telefone deve seguir o formato (XX) XXXXX-XXXX ou (XX) XXXX-XXXX"
    )
    @Schema(description = "Telefone com DDD", example = "(24) 98765-4321")
    private String telefone;

    private boolean braille;

    private boolean audioLivro;

    private boolean fonteGrande;

    private boolean libras;

    @Size(max = 200, message = "As outras necessidades deve ter no máximo 200 caracteres")
    private String outrasNecessidades;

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
