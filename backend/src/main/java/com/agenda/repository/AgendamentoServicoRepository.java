package com.agenda.repository;

import com.agenda.model.AgendamentoServico;
import com.agenda.model.Agendamento;
import com.agenda.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AgendamentoServicoRepository extends JpaRepository<AgendamentoServico, Long> {
    
    /**
     * Busca todos os serviços de um agendamento
     */
    List<AgendamentoServico> findByAgendamento(Agendamento agendamento);
    
    /**
     * Busca todos os agendamentos de um serviço
     */
    List<AgendamentoServico> findByServico(Servico servico);
    
    /**
     * Busca por agendamento e serviço específicos
     */
    Optional<AgendamentoServico> findByAgendamentoAndServico(Agendamento agendamento, Servico servico);
    
    /**
     * Verifica se existe relacionamento entre agendamento e serviço
     */
    boolean existsByAgendamentoAndServico(Agendamento agendamento, Servico servico);
    
    /**
     * Remove todos os serviços de um agendamento
     */
    void deleteByAgendamento(Agendamento agendamento);
    
    /**
     * Remove um serviço específico de um agendamento
     */
    void deleteByAgendamentoAndServico(Agendamento agendamento, Servico servico);
    
    /**
     * Busca agendamentos por serviço em um período
     */
    @Query("SELECT ags FROM AgendamentoServico ags WHERE ags.servico = :servico AND " +
           "ags.agendamento.data BETWEEN :dataInicio AND :dataFim")
    List<AgendamentoServico> findByServicoEPeriodo(@Param("servico") Servico servico,
                                                    @Param("dataInicio") String dataInicio,
                                                    @Param("dataFim") String dataFim);
    
    /**
     * Busca serviços de agendamentos por período
     */
    @Query("SELECT ags FROM AgendamentoServico ags WHERE " +
           "ags.agendamento.data BETWEEN :dataInicio AND :dataFim")
    List<AgendamentoServico> findByPeriodo(@Param("dataInicio") String dataInicio,
                                           @Param("dataFim") String dataFim);
    
    /**
     * Conta total de vezes que um serviço foi agendado
     */
    @Query("SELECT COUNT(ags) FROM AgendamentoServico ags WHERE ags.servico = :servico")
    long countByServico(@Param("servico") Servico servico);
    
    /**
     * Conta total de serviços em um agendamento
     */
    @Query("SELECT COUNT(ags) FROM AgendamentoServico ags WHERE ags.agendamento = :agendamento")
    long countByAgendamento(@Param("agendamento") Agendamento agendamento);
    
    /**
     * Busca serviços mais populares (mais agendados)
     */
    @Query("SELECT ags.servico, COUNT(ags) as total FROM AgendamentoServico ags " +
           "GROUP BY ags.servico ORDER BY total DESC")
    List<Object[]> findServicosMaisPopulares();
    
    /**
     * Busca serviços por agendamento ordenados por valor
     */
    @Query("SELECT ags FROM AgendamentoServico ags WHERE ags.agendamento = :agendamento " +
           "ORDER BY ags.valor DESC")
    List<AgendamentoServico> findByAgendamentoOrderByValorDesc(@Param("agendamento") Agendamento agendamento);
}
