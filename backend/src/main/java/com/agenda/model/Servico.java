package com.agenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "servicos")
public class Servico {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome do serviço é obrigatório")
    @Column(name = "nome", nullable = false)
    private String nome;
    
    @Column(name = "descricao", columnDefinition = "TEXT")
    private String descricao;
    
    @Column(name = "foto_url")
    private String fotoUrl;
    
    @NotNull(message = "Categoria é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
    
    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
    @Column(name = "preco", nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
    
    @NotNull(message = "Duração é obrigatória")
    @Column(name = "duracao_minutos", nullable = false)
    private Integer duracaoMinutos;
    
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    
    @Column(name = "ativo")
    private Boolean ativo = true;
    
    @OneToMany(mappedBy = "servico", cascade = CascadeType.ALL)
    private List<AgendamentoServico> agendamentosServicos;
    
    // Construtores
    public Servico() {
        this.dataCadastro = LocalDateTime.now();
        this.ativo = true;
    }
    
    public Servico(String nome, Categoria categoria, BigDecimal preco, Integer duracaoMinutos) {
        this();
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }
    
    // Métodos auxiliares
    public Duration getDuracao() {
        return Duration.ofMinutes(duracaoMinutos);
    }
    
    public void setDuracao(Duration duracao) {
        this.duracaoMinutos = (int) duracao.toMinutes();
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getFotoUrl() {
        return fotoUrl;
    }
    
    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    public BigDecimal getPreco() {
        return preco;
    }
    
    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }
    
    public Integer getDuracaoMinutos() {
        return duracaoMinutos;
    }
    
    public void setDuracaoMinutos(Integer duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }
    
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    
    public Boolean getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
    
    public List<AgendamentoServico> getAgendamentosServicos() {
        return agendamentosServicos;
    }
    
    public void setAgendamentosServicos(List<AgendamentoServico> agendamentosServicos) {
        this.agendamentosServicos = agendamentosServicos;
    }
    
    @Override
    public String toString() {
        return "Servico{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", fotoUrl='" + fotoUrl + '\'' +
                ", categoria=" + categoria +
                ", preco=" + preco +
                ", duracaoMinutos=" + duracaoMinutos +
                ", dataCadastro=" + dataCadastro +
                ", ativo=" + ativo +
                '}';
    }
}
