package com.biblioteca.controller;

import com.biblioteca.dto.request.LivroRequestDTO;
import com.biblioteca.dto.response.LivroResponseDTO;
import com.biblioteca.service.LivroService;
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
@RequestMapping("/livros")
@Tag(name = "Livros", description = "Gerenciamento de livros da Biblioteca Inclusiva")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service){
        this.service = service;
    }

    @Operation(summary = "Criar novo livro", description = "Cria um novo livro e associa categorias")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Livro criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou categoria não encontrada")
    })

    @PostMapping
    public ResponseEntity<LivroResponseDTO> criar(@Valid @RequestBody LivroRequestDTO dto){
        LivroResponseDTO response = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Listar todos os livros")
    @GetMapping
    public ResponseEntity<List<LivroResponseDTO>> listarTodos(){
        List<LivroResponseDTO> livros = service.listarTodos();
        return ResponseEntity.ok(livros);
    }

    @Operation(summary = "Buscar livro por ID")
    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> buscarPorId(@PathVariable Long id){
        LivroResponseDTO livro = service.buscarPorId(id);
        return ResponseEntity.ok(livro);
    }

    @Operation(summary = "Atualizar livro")
    @PutMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> atualizar(@PathVariable Long id,
                                                        @Valid @RequestBody LivroRequestDTO dto){
        LivroResponseDTO response = service.atualizar(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deletar livro")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
