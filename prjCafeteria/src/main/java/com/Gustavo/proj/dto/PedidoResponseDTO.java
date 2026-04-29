package com.Gustavo.proj.dto;

import java.time.LocalDateTime;

public record PedidoResponseDTO(
	    Long id,
	    String descricao,
	    Double valorTotal,
	    LocalDateTime dataPedido,
	    String nomeCliente
	) {}