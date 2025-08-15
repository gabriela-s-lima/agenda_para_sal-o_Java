package com.agenda.repository;

import com.agenda.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    /**
     * Busca cliente por telefone
     */
    Optional<Cliente> findByTelefone(String telefone);
    
    /**
     * Busca clientes por nome (contém)
     */
    List<Cliente> findByNomeCompletoContainingIgnoreCase(String nome);
    
    /**
     * Busca clientes ativos
     */
    List<Cliente> findByAtivoTrue();
    
    /**
     * Busca clientes inativos
     */
    List<Cliente> findByAtivoFalse();
    
    /**
     * Verifica se existe cliente com telefone
     */
    boolean existsByTelefone(String telefone);
    
    /**
     * Verifica se existe cliente com telefone diferente do ID fornecido
     */
    boolean existsByTelefoneAndIdNot(String telefone, Long id);
    
    /**
     * Busca clientes ordenados por nome
     */
    List<Cliente> findAllByOrderByNomeCompletoAsc();
    
    /**
     * Busca clientes ativos ordenados por nome
     */
    List<Cliente> findByAtivoTrueOrderByNomeCompletoAsc();
    
    /**
     * Busca clientes por nome ou telefone (contém)
     */
    @Query("SELECT c FROM Cliente c WHERE " +
           "LOWER(c.nomeCompleto) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "c.telefone LIKE CONCAT('%', :termo, '%')")
    List<Cliente> findByNomeOuTelefone(@Param("termo") String termo);
    
    /**
     * Conta total de clientes ativos
     */
    @Query("SELECT COUNT(c) FROM Cliente c WHERE c.ativo = true")
    long countClientesAtivos();
    
    /**
     * Conta total de clientes inativos
     */
    @Query("SELECT COUNT(c) FROM Cliente c WHERE c.ativo = false")
    long countClientesInativos();
}
