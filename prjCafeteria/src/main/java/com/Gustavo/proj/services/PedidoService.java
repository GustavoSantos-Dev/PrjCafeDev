package com.Gustavo.proj.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Gustavo.proj.dto.PedidoRequestDTO;
import com.Gustavo.proj.dto.PedidoResponseDTO;
import com.Gustavo.proj.entities.Cliente;
import com.Gustavo.proj.entities.Pedido;
import com.Gustavo.proj.repositories.ClienteRepository;
import com.Gustavo.proj.repositories.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepo;

    @Autowired
    private ClienteRepository clienteRepo;

    public PedidoResponseDTO criar(PedidoRequestDTO dto) {
        Cliente cliente = clienteRepo.findById(dto.clienteId())
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.descricao());
        pedido.setValorTotal(dto.valorTotal());
        pedido.setCliente(cliente); 
        
        pedido = pedidoRepo.save(pedido);
        
    
        return converterParaResponseDTO(pedido);
    }

    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepo.findAll().stream()
            .map(this::converterParaResponseDTO)
            .toList();
    }

    public PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto) {
        Pedido pedido = pedidoRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        
        Cliente cliente = clienteRepo.findById(dto.clienteId())
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        pedido.setDescricao(dto.descricao());
        pedido.setValorTotal(dto.valorTotal());
        pedido.setCliente(cliente);
        
        pedido = pedidoRepo.save(pedido);
        
        return converterParaResponseDTO(pedido);
    }

    public void excluir(Long id) {
        if (!pedidoRepo.existsById(id)) {
            throw new RuntimeException("Pedido não encontrado");
        }
        pedidoRepo.deleteById(id);
    }


    private PedidoResponseDTO converterParaResponseDTO(Pedido pedido) {
        return new PedidoResponseDTO(
            pedido.getId(),
            pedido.getDescricao(),
            pedido.getValorTotal(),
            pedido.getDataPedido(),
            pedido.getCliente().getNome() 
        );
    }
}