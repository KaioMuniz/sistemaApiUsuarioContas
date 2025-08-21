package br.com.cotiinformatica.dtos;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UsuarioMessage {

	private String nome;
	private String email;
	private String perfil;
	private LocalDateTime dataHoraCriacao;
}
