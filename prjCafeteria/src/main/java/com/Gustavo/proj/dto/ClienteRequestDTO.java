package com.Gustavo.proj.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(
	    @NotBlank String nome, 
	    @Email String email
	) {}