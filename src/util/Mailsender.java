package util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import jakarta.activation.*;
import java.util.Properties;
import java.io.File;

public class Mailsender {

    public void emailsend(String cusname, String cusemailid, String qrFilePath) {
        
            final String username = "aakashsaravanan2005@gmail.com"; // Your Gmail
            final String password = "oxyc mief ndgy ijcz";        // Gmail App Password

            // SMTP properties
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true"); // TLS
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.connectiontimeout", "10000"); // 10s
            props.put("mail.smtp.timeout", "10000");

            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });

            try {
                // Compose message
                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(username));
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(cusemailid));
                message.setSubject("Welcome to Our Supermarket! 🎉");

                // Text part
                MimeBodyPart textPart = new MimeBodyPart();
                textPart.setText("Hi " + cusname + ",\n\n" +
                        "Thank you for registering at our supermarket!\n" +
                        "We are excited to have you with us.\n" +
                        "Keep an eye on our latest offers, discounts, and promotions.\n\n" +
                        "Happy Shopping!\n- Aakash Supermarket Team");

                // Attachment part
                MimeBodyPart attachPart = new MimeBodyPart();
                File file = new File(qrFilePath);
                if (file.exists()) {
                    attachPart.attachFile(file);
                } else {
                    System.out.println("Attachment file not found: " + qrFilePath);
                }

                Multipart multipart = new MimeMultipart();
                multipart.addBodyPart(textPart);
                if (file.exists()) multipart.addBodyPart(attachPart);

                message.setContent(multipart);

                // Send email
                Transport.send(message);
                

            } catch (MessagingException | java.io.IOException e) {
                e.printStackTrace();
            }
    }
}
