package com.biblioteca.service;

import com.biblioteca.dto.request.UsuarioRequestDTO;
import com.biblioteca.dto.response.UsuarioResponseDTO;
import com.biblioteca.entity.PerfilAcessibilidade;
import com.biblioteca.entity.Usuario;
import com.biblioteca.exception.ResourceNotFoundException;
import com.biblioteca.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){
        this.repository = repository;
    }

    @Transactional
    public UsuarioResponseDTO criar(UsuarioRequestDTO dto){
        if(repository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Já existe um usuário cadastrado com esse email");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setDataNascimento(dto.getDataNascimento());
        usuario.setTelefone(dto.getTelefone());

        // Associar o perfil de acessibilidade
        PerfilAcessibilidade perfil = new PerfilAcessibilidade();
        perfil.setBraille(dto.isBraille());
        perfil.setAudioLivro(dto.isAudioLivro());
        perfil.setFonteGrande(dto.isFonteGrande());
        perfil.setLibras(dto.isLibras());
        perfil.setOutrasNecessidades(dto.getOutrasNecessidades());

        usuario.setPerfilAcessibilidade(perfil);

        Usuario usuarioSalvo = repository.save(usuario);
        return toResponseDTO(usuarioSalvo);
    }

    public List<UsuarioResponseDTO> listarTodos(){
        return repository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public UsuarioResponseDTO buscarPorId(Long id){
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));
        return toResponseDTO(usuario);
    }

    @Transactional
    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO dto){
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setDataNascimento(dto.getDataNascimento());
        usuario.setTelefone(dto.getTelefone());

        PerfilAcessibilidade perfil = usuario.getPerfilAcessibilidade();
        if(perfil != null){
            perfil.setBraille(dto.isBraille());
            perfil.setAudioLivro(dto.isAudioLivro());
            perfil.setFonteGrande(dto.isFonteGrande());
            perfil.setLibras(dto.isLibras());
            perfil.setOutrasNecessidades(dto.getOutrasNecessidades());
        }
        Usuario usuarioAtualizado = repository.save(usuario);
        return toResponseDTO(usuarioAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com ID: " + id));
        repository.delete(usuario);
    }

    private UsuarioResponseDTO toResponseDTO(Usuario usuario){
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());
        dto.setTelefone(usuario.getTelefone());
        dto.setDataNascimento(usuario.getDataNascimento());

        if(usuario.getPerfilAcessibilidade() != null){
            dto.setBraille(usuario.getPerfilAcessibilidade().isBraille());
            dto.setAudioLivro(usuario.getPerfilAcessibilidade().isAudioLivro());
            dto.setFonteGrande(usuario.getPerfilAcessibilidade().isFonteGrande());
            dto.setLibras(usuario.getPerfilAcessibilidade().isLibras());
            dto.setOutrasNecessidades(usuario.getPerfilAcessibilidade().getOutrasNecessidades());
        }
        return dto;
    }
}
