package com.Gustavo.proj.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PedidoRequestDTO(
	    @NotNull Long clienteId,
	    @NotBlank String descricao,
	    @Positive Double valorTotal
	) {}