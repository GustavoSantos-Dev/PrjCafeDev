package com.Gustavo.proj.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Gustavo.proj.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    // Desafio Extra: Buscar pedidos pelo nome do cliente
    @Query("SELECT p FROM Pedido p WHERE p.cliente.nome LIKE %:nome%")
    List<Pedido> findByClienteNome(@Param("nome") String nome);
}