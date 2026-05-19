package com.biblioteca.dto.response;

import java.time.LocalDate;

public class EmprestimoResponseDTO {

    private Long id;
    private Long usuarioId;
    private String nomeUsuario;
    private Long livroId;
    private String tituloLivro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private String status;
}
