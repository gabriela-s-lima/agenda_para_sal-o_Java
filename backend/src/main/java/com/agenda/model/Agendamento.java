package com.agenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "agendamentos")
public class Agendamento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Cliente é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    
    @NotNull(message = "Data é obrigatória")
    @Column(name = "data", nullable = false)
    private LocalDate data;
    
    @NotNull(message = "Horário de início é obrigatório")
    @Column(name = "horario_inicio", nullable = false)
    private LocalTime horarioInicio;
    
    @Column(name = "horario_fim")
    private LocalTime horarioFim;
    
    @Column(name = "valor_total", precision = 10, scale = 2)
    private BigDecimal valorTotal;
    
    @Column(name = "valor_sinal", precision = 10, scale = 2)
    private BigDecimal valorSinal;
    
    @Column(name = "valor_pagar_dia", precision = 10, scale = 2)
    private BigDecimal valorPagarDia;
    
    @Column(name = "desconto", precision = 10, scale = 2)
    private BigDecimal desconto;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pagamento_sinal")
    private FormaPagamento formaPagamentoSinal;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pagamento_dia")
    private FormaPagamento formaPagamentoDia;
    
    @Column(name = "observacoes", columnDefinition = "TEXT")
    private String observacoes;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusAgendamento status = StatusAgendamento.AGENDADO;
    
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    
    @OneToMany(mappedBy = "agendamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AgendamentoServico> agendamentosServicos;
    
    // Construtores
    public Agendamento() {
        this.dataCadastro = LocalDateTime.now();
        this.status = StatusAgendamento.AGENDADO;
    }
    
    public Agendamento(Cliente cliente, LocalDate data, LocalTime horarioInicio) {
        this();
        this.cliente = cliente;
        this.data = data;
        this.horarioInicio = horarioInicio;
    }
    
    // Métodos auxiliares
    public void calcularHorarioFim() {
        if (this.horarioInicio != null && !this.agendamentosServicos.isEmpty()) {
            int duracaoTotal = this.agendamentosServicos.stream()
                    .mapToInt(ags -> ags.getServico().getDuracaoMinutos())
                    .sum();
            this.horarioFim = this.horarioInicio.plusMinutes(duracaoTotal);
        }
    }
    
    public void calcularValorTotal() {
        if (!this.agendamentosServicos.isEmpty()) {
            this.valorTotal = this.agendamentosServicos.stream()
                    .map(ags -> ags.getValor())
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
    }
    
    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }
    
    public void setHorarioInicio(LocalTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }
    
    public LocalTime getHorarioFim() {
        return horarioFim;
    }
    
    public void setHorarioFim(LocalTime horarioFim) {
        this.horarioFim = horarioFim;
    }
    
    public BigDecimal getValorTotal() {
        return valorTotal;
    }
    
    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    public BigDecimal getValorSinal() {
        return valorSinal;
    }
    
    public void setValorSinal(BigDecimal valorSinal) {
        this.valorSinal = valorSinal;
    }
    
    public BigDecimal getValorPagarDia() {
        return valorPagarDia;
    }
    
    public void setValorPagarDia(BigDecimal valorPagarDia) {
        this.valorPagarDia = valorPagarDia;
    }
    
    public BigDecimal getDesconto() {
        return desconto;
    }
    
    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }
    
    public FormaPagamento getFormaPagamentoSinal() {
        return formaPagamentoSinal;
    }
    
    public void setFormaPagamentoSinal(FormaPagamento formaPagamentoSinal) {
        this.formaPagamentoSinal = formaPagamentoSinal;
    }
    
    public FormaPagamento getFormaPagamentoDia() {
        return formaPagamentoDia;
    }
    
    public void setFormaPagamentoDia(FormaPagamento formaPagamentoDia) {
        this.formaPagamentoDia = formaPagamentoDia;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public StatusAgendamento getStatus() {
        return status;
    }
    
    public void setStatus(StatusAgendamento status) {
        this.status = status;
    }
    
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    
    public List<AgendamentoServico> getAgendamentosServicos() {
        return agendamentosServicos;
    }
    
    public void setAgendamentosServicos(List<AgendamentoServico> agendamentosServicos) {
        this.agendamentosServicos = agendamentosServicos;
    }
    
    @Override
    public String toString() {
        return "Agendamento{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", data=" + data +
                ", horarioInicio=" + horarioInicio +
                ", horarioFim=" + horarioFim +
                ", valorTotal=" + valorTotal +
                ", status=" + status +
                '}';
    }
}
