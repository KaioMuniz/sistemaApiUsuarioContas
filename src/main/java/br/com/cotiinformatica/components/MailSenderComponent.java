package br.com.cotiinformatica.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class MailSenderComponent {

	@Autowired JavaMailSender javaMailSender;
	
	/*
	 * to -> Endereço de email do destinatário da mensagem
	 * subject -> Assunto da mensagem
	 * body -> Corpo / conteúdo da mensagem
	 */
	public void send(String to, String subject, String body, boolean isHtml) {
		
		try {
			
			var message = javaMailSender.createMimeMessage();
			var helper = new MimeMessageHelper(message, true, "UTF-8");
			
			helper.setTo(to); //destinatário
			helper.setSubject(subject); //assunto
			helper.setText(body, isHtml); //corpo do email em formato HTML
			
			//enviando o email
			javaMailSender.send(message);
		}
		catch(Exception e) {
			e.printStackTrace(); //imprimir um log local do erro
		}
	}
}
