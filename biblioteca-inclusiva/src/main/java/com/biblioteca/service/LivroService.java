package com.biblioteca.service;

import com.biblioteca.dto.request.LivroRequestDTO;
import com.biblioteca.dto.response.CategoriaResponseDTO;
import com.biblioteca.dto.response.LivroResponseDTO;
import com.biblioteca.entity.Categoria;
import com.biblioteca.entity.Livro;
import com.biblioteca.repository.CategoriaRepository;
import com.biblioteca.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final CategoriaRepository categoriaRepository;

    @Autowired
    public LivroService(LivroRepository livroRepository, CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO dto){
        Livro livro = new Livro();
        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setDisponivel(true);
        livro.setQuantidadeExemplares(dto.getQuantidadeExemplares());

        // Associar categorias ao livro
        if(dto.getCategoriasIds() != null && !dto.getCategoriasIds().isEmpty()){
            List<Categoria> categorias = new ArrayList<>();
            for (Long catId : dto.getCategoriasIds()){
                Categoria categoria = categoriaRepository.findById(catId)
                        .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada com ID: " + catId));
                categorias.add(categoria);
            }
            livro.setCategorias(categorias);
        }

        Livro livroSalvo = livroRepository.save(livro);
        return toResponseDTO(livroSalvo);
    }

    public List<LivroResponseDTO> listarTodos(){
        return livroRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public LivroResponseDTO buscarPorId(Long id){
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com ID: " + id));
        return toResponseDTO(livro);
    }

    @Transactional
    public LivroResponseDTO atualizar(Long id, LivroRequestDTO dto){
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com ID: " + id));

        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setQuantidadeExemplares(dto.getQuantidadeExemplares());

        if(dto.getCategoriasIds() != null){
            List<Categoria> categorias = new ArrayList<>();
            for(Long catId  : dto.getCategoriasIds()){
                Categoria categoria = categoriaRepository.findById(catId)
                        .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada com ID: " + catId));
                categorias.add(categoria);
            }
            livro.setCategorias(categorias);
        }
        Livro livroAtualizado = livroRepository.save(livro);
        return toResponseDTO(livroAtualizado);
    }

    @Transactional
    public void deletar(Long id){
        if(livroRepository.existsById(id)){
            throw new EntityNotFoundException("Livro não encontrado com ID: " + id);
        }
        livroRepository.deleteById(id);
    }

    private LivroResponseDTO toResponseDTO(Livro livro){
        LivroResponseDTO dto = new LivroResponseDTO();
        dto.setId(livro.getId());
        dto.setTitulo(livro.getTitulo());
        dto.setAutor(livro.getAutor());
        dto.setIsbn(livro.getIsbn());
        dto.setAnoPublicacao(livro.getAnoPublicacao());
        dto.setDisponivel(livro.isDisponivel());
        dto.setQuantidadeExemplares(livro.getQuantidadeExemplares());

        if(livro.getCategorias() != null){
            List<CategoriaResponseDTO> categoriasDTO = livro.getCategorias().stream()
                    .map(this::toCategoriaResponseDTO)
                    .toList();
            dto.setCategorias(categoriasDTO);
        }
        return dto;
    }

    private CategoriaResponseDTO toCategoriaResponseDTO(Categoria categoria){
        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.setId(categoria.getId());
        dto.setNome(categoria.getNome());
        dto.setDescricao(categoria.getDescricao());
        return dto;
    }
}
