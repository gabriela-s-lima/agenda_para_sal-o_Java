package com.agenda.repository;

import com.agenda.model.Servico;
import com.agenda.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {
    
    /**
     * Busca serviço por nome
     */
    Optional<Servico> findByNome(String nome);
    
    /**
     * Busca serviço por nome (ignora maiúsculas/minúsculas)
     */
    Optional<Servico> findByNomeIgnoreCase(String nome);
    
    /**
     * Busca serviços por nome (contém)
     */
    List<Servico> findByNomeContainingIgnoreCase(String nome);
    
    /**
     * Busca serviços por categoria
     */
    List<Servico> findByCategoria(Categoria categoria);
    
    /**
     * Busca serviços por categoria ativa
     */
    List<Servico> findByCategoriaAndAtivoTrue(Categoria categoria);
    
    /**
     * Busca serviços ativos
     */
    List<Servico> findByAtivoTrue();
    
    /**
     * Busca serviços inativos
     */
    List<Servico> findByAtivoFalse();
    
    /**
     * Busca serviços por faixa de preço
     */
    List<Servico> findByPrecoBetween(BigDecimal precoMin, BigDecimal precoMax);
    
    /**
     * Busca serviços por preço maior ou igual
     */
    List<Servico> findByPrecoGreaterThanEqual(BigDecimal preco);
    
    /**
     * Busca serviços por preço menor ou igual
     */
    List<Servico> findByPrecoLessThanEqual(BigDecimal preco);
    
    /**
     * Busca serviços por duração (em minutos)
     */
    List<Servico> findByDuracaoMinutos(Integer duracaoMinutos);
    
    /**
     * Busca serviços por duração menor ou igual
     */
    List<Servico> findByDuracaoMinutosLessThanEqual(Integer duracaoMinutos);
    
    /**
     * Busca serviços por duração maior ou igual
     */
    List<Servico> findByDuracaoMinutosGreaterThanEqual(Integer duracaoMinutos);
    
    /**
     * Verifica se existe serviço com nome
     */
    boolean existsByNome(String nome);
    
    /**
     * Verifica se existe serviço com nome diferente do ID fornecido
     */
    boolean existsByNomeAndIdNot(String nome, Long id);
    
    /**
     * Busca serviços ordenados por nome
     */
    List<Servico> findAllByOrderByNomeAsc();
    
    /**
     * Busca serviços ativos ordenados por nome
     */
    List<Servico> findByAtivoTrueOrderByNomeAsc();
    
    /**
     * Busca serviços ordenados por preço (crescente)
     */
    List<Servico> findByAtivoTrueOrderByPrecoAsc();
    
    /**
     * Busca serviços ordenados por preço (decrescente)
     */
    List<Servico> findByAtivoTrueOrderByPrecoDesc();
    
    /**
     * Busca serviços por termo de busca
     */
    @Query("SELECT s FROM Servico s WHERE " +
           "LOWER(s.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(s.descricao) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Servico> findByTermoBusca(@Param("termo") String termo);
    
    /**
     * Busca serviços por categoria e termo de busca
     */
    @Query("SELECT s FROM Servico s WHERE s.categoria = :categoria AND " +
           "(LOWER(s.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(s.descricao) LIKE LOWER(CONCAT('%', :termo, '%')))")
    List<Servico> findByCategoriaAndTermoBusca(@Param("categoria") Categoria categoria, 
                                               @Param("termo") String termo);
    
    /**
     * Conta total de serviços ativos
     */
    @Query("SELECT COUNT(s) FROM Servico s WHERE s.ativo = true")
    long countServicosAtivos();
    
    /**
     * Conta total de serviços por categoria
     */
    @Query("SELECT COUNT(s) FROM Servico s WHERE s.categoria = :categoria AND s.ativo = true")
    long countServicosPorCategoria(@Param("categoria") Categoria categoria);
}
