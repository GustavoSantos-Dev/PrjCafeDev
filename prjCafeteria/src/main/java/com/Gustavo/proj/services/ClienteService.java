package com.Gustavo.proj.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Gustavo.proj.dto.ClienteRequestDTO;
import com.Gustavo.proj.dto.ClienteResponseDTO;
import com.Gustavo.proj.entities.Cliente;
import com.Gustavo.proj.repositories.ClienteRepository;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository repository;


    public ClienteResponseDTO salvar(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        
        cliente = repository.save(cliente);
        
        return new ClienteResponseDTO(cliente.getId(), cliente.getNome(), cliente.getEmail());
    }

    public List<ClienteResponseDTO> listar(String nome) {
        List<Cliente> lista = (nome != null) 
            ? repository.findByNomeContainingIgnoreCase(nome) 
            : repository.findAll();
            
        // Converte a lista de Entities para ResponseDTOs
        return lista.stream()
            .map(c -> new ClienteResponseDTO(c.getId(), c.getNome(), c.getEmail()))
            .toList();
    }

    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        Cliente cliente = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        
        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        
        cliente = repository.save(cliente);
        
        return new ClienteResponseDTO(cliente.getId(), cliente.getNome(), cliente.getEmail());
    }

    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }
        repository.deleteById(id);
    }
}