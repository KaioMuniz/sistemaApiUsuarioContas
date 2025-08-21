package br.com.cotiinformatica.components;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.cotiinformatica.dtos.UsuarioMessage;

@Component
public class RabbitMQProducerComponent {

	@Autowired RabbitTemplate rabbitTemplate;
	@Autowired ObjectMapper objectMapper;
	@Autowired Queue queue;
	
	/*
	 * Método para enviar os dados do usuário
	 * para a fila da mensageria
	 */
	public void send(UsuarioMessage usuarioMessage) {
		
		try {
			
			//converter os dados do usuário em JSON
			var json = objectMapper.writeValueAsString(usuarioMessage);
			
			//gravar os dados na fila
			rabbitTemplate.convertAndSend(queue.getName(), json);
		}
		catch(Exception e) {
			e.printStackTrace(); //log no servidor
		}
	}
}
