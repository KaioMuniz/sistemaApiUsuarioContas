package br.com.cotiinformatica.components;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.cotiinformatica.dtos.UsuarioMessage;

@Component
public class RabbitMQConsumerComponent {
	
	@Autowired MailSenderComponent mailSenderComponent;
	@Autowired ObjectMapper objectMapper;
	
	/*
	 * Método para ler e processar cada mensagem contida na fila
	 */
	@RabbitListener(queues = "usuarios")
	public void consume(@Payload String payload) {
		
		try {
			
			//lendo os dados do usuário obtido da fila.
			var usuario = objectMapper.readValue(payload, UsuarioMessage.class);
			
			//enviar o email de boas vindas
			enviarMensagemDeBoasVindas(usuario);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * Método auxiliar para escrever o email de boas vindas
	 */
	private void enviarMensagemDeBoasVindas(UsuarioMessage usuario) {
	    var to = usuario.getEmail();
	    var subject = "Parabéns " + usuario.getNome() + ", sua conta foi criada com sucesso na COTI Informática.";
	    var body = """
	        <!DOCTYPE html>
	        <html>
	        <head>
	            <meta charset="UTF-8" />
	            <title>Bem-vindo(a) à COTI Informática</title>
	        </head>
	        <body style="font-family: Arial, sans-serif; background-color: #f7f7f7; padding: 20px;">
	            <table align="center" width="600" cellpadding="0" cellspacing="0" style="background-color: #ffffff; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1);">
	                <tr>
	                    <td style="text-align: center;">
	                        <h1 style="color: #0A6EBD;">Seja bem-vindo(a), %s!</h1>
	                        <p style="font-size: 16px; color: #333333;">Estamos muito felizes em ter você conosco na COTI Informática.</p>
	                        <p style="font-size: 16px; color: #333333;">Sua conta foi criada com sucesso e agora você já pode começar a utilizar todos os nossos serviços.</p>
	                        <p style="margin-top: 24px;">Qualquer dúvida, estamos à disposição para te ajudar.</p>
	                        <a href="https://www.cotiinformatica.com.br" style="display: inline-block; padding: 12px 24px; background-color: #0A6EBD; color: #ffffff; text-decoration: none; border-radius: 4px; margin-top: 24px;">Acessar agora</a>
	                        <p style="font-size: 14px; color: #777777; margin-top: 24px;">Equipe COTI Informática</p>
	                    </td>
	                </tr>
	            </table>
	        </body>
	        </html>
	        """.formatted(usuario.getNome());

	    mailSenderComponent.send(to, subject, body, true);
	}

}
