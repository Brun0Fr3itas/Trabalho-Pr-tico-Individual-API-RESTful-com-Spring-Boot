package com.biblioteca.service;

import com.biblioteca.dto.request.EmprestimoRequestDTO;
import com.biblioteca.dto.response.EmprestimoResponseDTO;
import com.biblioteca.entity.Emprestimo;
import com.biblioteca.entity.Livro;
import com.biblioteca.entity.Usuario;
import com.biblioteca.repository.EmprestimoRepository;
import com.biblioteca.repository.LivroRepository;
import com.biblioteca.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository,
                             UsuarioRepository usuarioRepository,
                             LivroRepository livroRepository){
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
    }

    @Transactional
    public EmprestimoResponseDTO criar(EmprestimoRequestDTO dto){
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + dto.getUsuarioId()));

        Livro livro = livroRepository.findById(dto.getLivroId())
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com ID: " + dto.getLivroId()));

        if(!livro.isDisponivel() || livro.getQuantidadeExemplares() <= 0){
            throw new RuntimeException("Livro indisponível para empréstimo.");
        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setUsuario(usuario);
        emprestimo.setLivro(livro);
        emprestimo.setDataEmprestimo(LocalDate.now());

        LocalDate dataPrevista = dto.getDataDevolucaoPrevista() != null ?
                // Devolução prevista em 2 semanas foi baseado em uma pesquisa de google, conforme encontrará nos prints
                dto.getDataDevolucaoPrevista() : LocalDate.now().plusDays(14);
        emprestimo.setDataDevolucaoPrevista(dataPrevista);

        emprestimo.setStatus("ATIVO");

        livro.setQuantidadeExemplares(livro.getQuantidadeExemplares() - 1);
        if(livro.getQuantidadeExemplares() == 0){
            livro.setDisponivel(false);
        }
        Emprestimo emprestimoSalvo = emprestimoRepository.save(emprestimo);
        return toResponseDTO(emprestimoSalvo);
    }

    public List<EmprestimoResponseDTO> listarTodos(){
        return emprestimoRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public EmprestimoResponseDTO buscarPorId(Long id){
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Empréstimo não encontrado com ID: " + id));
        return toResponseDTO(emprestimo);
    }

    @Transactional
    public EmprestimoResponseDTO atualizar(Long id, EmprestimoRequestDTO dto){
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Empréstimo não encontrado"));

        if("DEVOLVIDO".equals(emprestimo.getStatus())){
            throw new RuntimeException("O empréstimo já foi devolvido.");
        }

        emprestimo.setDataDevolucaoRealizado(LocalDate.now());
        emprestimo.setStatus("DEVOLVIDO");

        Livro livro = emprestimo.getLivro();
        livro.setQuantidadeExemplares(livro.getQuantidadeExemplares() + 1);
        livro.setDisponivel(true);

        Emprestimo emprestimoAtualizado = emprestimoRepository.save(emprestimo);
        return toResponseDTO(emprestimoAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        if(!emprestimoRepository.existsById(id)){
            throw new EntityNotFoundException("Empréstimo não encontrado com ID: " + id);
        }
        emprestimoRepository.deleteById(id);
    }

    private EmprestimoResponseDTO toResponseDTO(Emprestimo emprestimo){
        EmprestimoResponseDTO dto = new EmprestimoResponseDTO();
        dto.setId(emprestimo.getId());
        dto.setUsuarioId(emprestimo.getUsuario().getId());
        dto.setNomeUsuario(emprestimo.getUsuario().getNome());
        dto.setLivroId(emprestimo.getLivro().getId());
        dto.setTituloLivro(emprestimo.getLivro().getTitulo());
        dto.setDataEmprestimo(emprestimo.getDataEmprestimo());
        dto.setDataDevolucaoPrevista(emprestimo.getDataDevolucaoPrevista());
        dto.setDataDevolucaoRealizado(emprestimo.getDataDevolucaoRealizado());
        dto.setStatus(emprestimo.getStatus());
        return dto;
    }
}
