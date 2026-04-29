package com.Gustavo.proj.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Gustavo.proj.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByNomeContainingIgnoreCase(String nome);
}