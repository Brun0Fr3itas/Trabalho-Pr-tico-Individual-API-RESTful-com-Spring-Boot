package com.biblioteca.service;

import com.biblioteca.dto.request.CategoriaRequestDTO;
import com.biblioteca.dto.response.CategoriaResponseDTO;
import com.biblioteca.entity.Categoria;
import com.biblioteca.repository.CategoriaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) { this.repository = repository; }

    @Transactional
    public CategoriaResponseDTO criar(CategoriaRequestDTO dto){
        if(repository.existsByNome(dto.getNome())){
            throw new RuntimeException("Já existe uma categoria o nome. " +  dto.getNome());
        }

        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());

        Categoria categoriaSalvo = repository.save(categoria);
        return toResponseDTO(categoriaSalvo);
    }

    public List<CategoriaResponseDTO> listarTodos(){
        return repository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public CategoriaResponseDTO buscarPorId(Long id){
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada com ID: " + id));
        return toResponseDTO(categoria);
    }

    @Transactional
    public CategoriaResponseDTO atualizar(Long id, CategoriaRequestDTO dto){
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada com ID: " + id));

        if(!categoria.getNome().equals(dto.getNome()) && repository.existsByNome(dto.getNome())){
            throw new RuntimeException("Já existe uma categoria com o nome: " + dto.getNome());
        }

        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());

        Categoria categoriaAtualizado = repository.save(categoria);
        return toResponseDTO(categoriaAtualizado);
    }

    @Transactional
    public void deletar(Long id){
        if(!repository.existsById(id)){
            throw new EntityNotFoundException("Categoria não encontrada com ID: " + id);
        }
        repository.deleteById(id);
    }

    private CategoriaResponseDTO toResponseDTO(Categoria categoria){
        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.setId(categoria.getId());
        dto.setNome(categoria.getNome());
        dto.setDescricao(categoria.getDescricao());
        return dto;
    }
}
