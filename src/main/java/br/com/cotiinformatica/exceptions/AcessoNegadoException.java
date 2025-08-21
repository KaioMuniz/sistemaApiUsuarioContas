package br.com.cotiinformatica.exceptions;

@SuppressWarnings("serial")
public class AcessoNegadoException extends RuntimeException {
	
	/*
	 * Mensagem de erro padrão
	 */
	@Override
	public String getMessage() {	
		return "Acesso negado. Usuário inválido";
	}
}
