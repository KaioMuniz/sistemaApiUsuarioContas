package br.com.cotiinformatica.configurations;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfiguration {

	@Bean
	Queue queue() {
		// definir o nome da fila que será criada no RabbitMQ
		// true -> a fila não seja apagada quando o servidor for reiniciado
		return new Queue("usuarios", true);
	}
}
