package com.agenda.repository;

import com.agenda.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    
    /**
     * Busca categoria por nome
     */
    Optional<Categoria> findByNome(String nome);
    
    /**
     * Busca categoria por nome (ignora maiúsculas/minúsculas)
     */
    Optional<Categoria> findByNomeIgnoreCase(String nome);
    
    /**
     * Busca categorias por nome (contém)
     */
    List<Categoria> findByNomeContainingIgnoreCase(String nome);
    
    /**
     * Busca categorias ativas
     */
    List<Categoria> findByAtivoTrue();
    
    /**
     * Busca categorias inativas
     */
    List<Categoria> findByAtivoFalse();
    
    /**
     * Verifica se existe categoria com nome
     */
    boolean existsByNome(String nome);
    
    /**
     * Verifica se existe categoria com nome diferente do ID fornecido
     */
    boolean existsByNomeAndIdNot(String nome, Long id);
    
    /**
     * Busca categorias ordenadas por nome
     */
    List<Categoria> findAllByOrderByNomeAsc();
    
    /**
     * Busca categorias ativas ordenadas por nome
     */
    List<Categoria> findByAtivoTrueOrderByNomeAsc();
    
    /**
     * Busca categorias que possuem serviços
     */
    @Query("SELECT DISTINCT c FROM Categoria c JOIN c.servicos s WHERE c.ativo = true")
    List<Categoria> findCategoriasComServicos();
    
    /**
     * Conta total de categorias ativas
     */
    @Query("SELECT COUNT(c) FROM Categoria c WHERE c.ativo = true")
    long countCategoriasAtivas();
    
    /**
     * Conta total de categorias inativas
     */
    @Query("SELECT COUNT(c) FROM Categoria c WHERE c.ativo = false")
    long countCategoriasInativas();
    
    /**
     * Busca categorias por termo de busca
     */
    @Query("SELECT c FROM Categoria c WHERE " +
           "LOWER(c.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(c.descricao) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Categoria> findByTermoBusca(@Param("termo") String termo);
}
