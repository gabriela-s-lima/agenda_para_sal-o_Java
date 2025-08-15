package com.agenda.repository;

import com.agenda.model.Agendamento;
import com.agenda.model.Cliente;
import com.agenda.model.StatusAgendamento;
import com.agenda.model.FormaPagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    
    /**
     * Busca agendamentos por cliente
     */
    List<Agendamento> findByCliente(Cliente cliente);
    
    /**
     * Busca agendamentos por cliente e status
     */
    List<Agendamento> findByClienteAndStatus(Cliente cliente, StatusAgendamento status);
    
    /**
     * Busca agendamentos por data
     */
    List<Agendamento> findByData(LocalDate data);
    
    /**
     * Busca agendamentos por data e status
     */
    List<Agendamento> findByDataAndStatus(LocalDate data, StatusAgendamento status);
    
    /**
     * Busca agendamentos por período (entre datas)
     */
    List<Agendamento> findByDataBetween(LocalDate dataInicio, LocalDate dataFim);
    
    /**
     * Busca agendamentos por período e status
     */
    List<Agendamento> findByDataBetweenAndStatus(LocalDate dataInicio, LocalDate dataFim, StatusAgendamento status);
    
    /**
     * Busca agendamentos por status
     */
    List<Agendamento> findByStatus(StatusAgendamento status);
    
    /**
     * Busca agendamentos por forma de pagamento do sinal
     */
    List<Agendamento> findByFormaPagamentoSinal(FormaPagamento formaPagamento);
    
    /**
     * Busca agendamentos por forma de pagamento do dia
     */
    List<Agendamento> findByFormaPagamentoDia(FormaPagamento formaPagamento);
    
    /**
     * Busca agendamentos por cliente e período
     */
    List<Agendamento> findByClienteAndDataBetween(Cliente cliente, LocalDate dataInicio, LocalDate dataFim);
    
    /**
     * Busca agendamentos por data ordenados por horário
     */
    List<Agendamento> findByDataOrderByHorarioInicioAsc(LocalDate data);
    
    /**
     * Busca agendamentos por período ordenados por data e horário
     */
    List<Agendamento> findByDataBetweenOrderByDataAscHorarioInicioAsc(LocalDate dataInicio, LocalDate dataFim);
    
    /**
     * Busca agendamentos por cliente ordenados por data
     */
    List<Agendamento> findByClienteOrderByDataDescHorarioInicioDesc(Cliente cliente);
    
    /**
     * Busca agendamentos ativos (não cancelados)
     */
    @Query("SELECT a FROM Agendamento a WHERE a.status != 'CANCELADO' ORDER BY a.data ASC, a.horarioInicio ASC")
    List<Agendamento> findAgendamentosAtivos();
    
    /**
     * Busca agendamentos do dia atual
     */
    @Query("SELECT a FROM Agendamento a WHERE a.data = CURRENT_DATE ORDER BY a.horarioInicio ASC")
    List<Agendamento> findAgendamentosHoje();
    
    /**
     * Busca agendamentos da semana atual
     */
    @Query("SELECT a FROM Agendamento a WHERE a.data BETWEEN :inicioSemana AND :fimSemana ORDER BY a.data ASC, a.horarioInicio ASC")
    List<Agendamento> findAgendamentosSemana(@Param("inicioSemana") LocalDate inicioSemana, 
                                             @Param("fimSemana") LocalDate fimSemana);
    
    /**
     * Busca agendamentos do mês atual
     */
    @Query("SELECT a FROM Agendamento a WHERE YEAR(a.data) = YEAR(CURRENT_DATE) AND MONTH(a.data) = MONTH(CURRENT_DATE) ORDER BY a.data ASC, a.horarioInicio ASC")
    List<Agendamento> findAgendamentosMesAtual();
    
    /**
     * Busca agendamentos do ano atual
     */
    @Query("SELECT a FROM Agendamento a WHERE YEAR(a.data) = YEAR(CURRENT_DATE) ORDER BY a.data ASC, a.horarioInicio ASC")
    List<Agendamento> findAgendamentosAnoAtual();
    
    /**
     * Busca agendamentos por mês e ano específicos
     */
    @Query("SELECT a FROM Agendamento a WHERE YEAR(a.data) = :ano AND MONTH(a.data) = :mes ORDER BY a.data ASC, a.horarioInicio ASC")
    List<Agendamento> findAgendamentosPorMesAno(@Param("mes") int mes, @Param("ano") int ano);
    
    /**
     * Busca agendamentos por período e cliente
     */
    @Query("SELECT a FROM Agendamento a WHERE a.cliente = :cliente AND a.data BETWEEN :dataInicio AND :dataFim ORDER BY a.data ASC, a.horarioInicio ASC")
    List<Agendamento> findAgendamentosPorClienteEPeriodo(@Param("cliente") Cliente cliente,
                                                          @Param("dataInicio") LocalDate dataInicio,
                                                          @Param("dataFim") LocalDate dataFim);
    
    /**
     * Conta agendamentos por status
     */
    @Query("SELECT COUNT(a) FROM Agendamento a WHERE a.status = :status")
    long countByStatus(@Param("status") StatusAgendamento status);
    
    /**
     * Conta agendamentos por data
     */
    @Query("SELECT COUNT(a) FROM Agendamento a WHERE a.data = :data")
    long countByData(@Param("data") LocalDate data);
    
    /**
     * Conta agendamentos por período
     */
    @Query("SELECT COUNT(a) FROM Agendamento a WHERE a.data BETWEEN :dataInicio AND :dataFim")
    long countByPeriodo(@Param("dataInicio") LocalDate dataInicio, @Param("dataFim") LocalDate dataFim);
    
    /**
     * Busca agendamentos com conflito de horário
     */
    @Query("SELECT a FROM Agendamento a WHERE a.data = :data AND a.status != 'CANCELADO' AND " +
           "((a.horarioInicio BETWEEN :horarioInicio AND :horarioFim) OR " +
           "(a.horarioFim BETWEEN :horarioInicio AND :horarioFim) OR " +
           "(:horarioInicio BETWEEN a.horarioInicio AND a.horarioFim))")
    List<Agendamento> findConflitosHorario(@Param("data") LocalDate data,
                                           @Param("horarioInicio") String horarioInicio,
                                           @Param("horarioFim") String horarioFim);
}
