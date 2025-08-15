package com.agenda.model;

public enum FormaPagamento {
    DINHEIRO("Dinheiro"),
    PIX("PIX"),
    DEBITO("Débito"),
    CREDITO("Crédito"),
    TRANSFERENCIA("Transferência");
    
    private final String descricao;
    
    FormaPagamento(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    @Override
    public String toString() {
        return descricao;
    }
}
