package br.gov.detran;

import java.io.UnsupportedEncodingException;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class App {

    public static void main(String[] args) {
        // ====== AJUSTE ESSES DADOS ======
        String to = "pedro.campos@detran.df.gov.br"; // quem vai receber o teste
        String from = "no-reply@detran.df.gov.br";   // do print que você mandou
        String displayName = "Acesso Detran";        // nome que aparece pro usuário
        String host = "hayabusa.detran.df";          // servidor SMTP
        // =================================

        // Configurações do servidor SMTP (sem TLS, sem auth)
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "25");
        props.put("mail.smtp.auth", "false");            // sem usuário/senha
        props.put("mail.smtp.starttls.enable", "false"); // sem TLS/SSL

        // Como não tem autenticação, não precisa de Authenticator
        Session session = Session.getInstance(props);

        try {
            // Monta a mensagem
            MimeMessage message = new MimeMessage(session);

            // Remetente com display name
            message.setFrom(new InternetAddress(from, displayName));

            // Destinatário
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(to)
            );

            // Assunto e corpo
            message.setSubject("Teste de e-mail via Hayabusa");
            message.setText("Esse é um e-mail de teste enviado pelo servidor Hayabusa via Java.");

            // Envia
            Transport.send(message);

            System.out.println("E-mail enviado com sucesso!");

        } catch (MessagingException | UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}
