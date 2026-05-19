package com.biblioteca.repository;

import com.biblioteca.entity.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    List<Emprestimo> findByUsuarioId(Long id);

    List<Emprestimo> findByLivroId(Long id);

    List<Emprestimo> findByDataDevolucaoRealizadoIsNull();

    List<Emprestimo> findByDataDevolucaoPrevistaBeforeAndDataDevolucaoRealizadoIsNull(LocalDate data);
}
