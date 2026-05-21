package com.biblioteca.controller;

import com.biblioteca.dto.request.EmprestimoRequestDTO;
import com.biblioteca.dto.response.EmprestimoResponseDTO;
import com.biblioteca.service.EmprestimoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimos")
@Tag(name = "Empréstimos", description = "Gerenciamento de empréstimos de livros da Biblioteca Inclusiva")
public class EmprestimoController {

    private final EmprestimoService service;

    public EmprestimoController(EmprestimoService service) {
        this.service = service;
    }

    @Operation(summary = "Criar novo empréstimo", description = "Cria um novo empréstimo vinculando usuário e livro")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Empréstimo criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos, livro indisponível ou usuário não encontrado")
    })

    @PostMapping
    public ResponseEntity<EmprestimoResponseDTO> criar(@Valid @RequestBody EmprestimoRequestDTO dto) {
        EmprestimoResponseDTO response = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Listar todos os empréstimos")
    @GetMapping
    public ResponseEntity<List<EmprestimoResponseDTO>> listarTodos() {
        List<EmprestimoResponseDTO> emprestimos = service.listarTodos();
        return ResponseEntity.ok(emprestimos);
    }

    @Operation(summary = "Buscar empréstimo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<EmprestimoResponseDTO> buscarPorId(@PathVariable Long id) {
        EmprestimoResponseDTO emprestimo = service.buscarPorId(id);
        return ResponseEntity.ok(emprestimo);
    }

    @Operation(summary = "Atualizar empréstimo", description = "Atualiza a devolução de um empréstimo")
    @PatchMapping("/{id}/devolucao")
    public ResponseEntity<EmprestimoResponseDTO> atualizarDevolucao(@PathVariable Long id){
        EmprestimoResponseDTO response = service.atualizar(id, null);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deletar empréstimo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
