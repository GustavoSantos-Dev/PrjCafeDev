package com.Gustavo.proj.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private Double valorTotal;
    private LocalDateTime dataPedido = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    // Getters e Setters
    public Long getId() {
    	return id;
    	}
    public void setId(Long id) { 
    	this.id = id;
    	}
    public String getDescricao() {
    	return descricao;
    	}
    public void setDescricao(String descricao) { 
    	this.descricao = descricao; 
    }
    public Double getValorTotal() {
    	return valorTotal;
    	}
    public void setValorTotal(Double valorTotal) { 
    	this.valorTotal = valorTotal;
    	}
    public LocalDateTime getDataPedido() { 
    	return dataPedido;
    	}
    public void setDataPedido(LocalDateTime dataPedido) {
    	this.dataPedido = dataPedido; 
    	}
    public Cliente getCliente() { 
    	return cliente; 
    	}
    public void setCliente(Cliente cliente) {
    	this.cliente = cliente; 
    	}
}