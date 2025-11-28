
package util;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class Productaddmailsend {
    
    public static void productaddmail(String id)
    {
        
        String fromEmail = "aakashsaravanan2005@gmail.com";
        String password = "oxyc mief ndgy ijcz"; 

        String tomail = "aakashhasakaa2005@gmail.com";
        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

       
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(tomail));
            message.setSubject("⚠️ Stock is low for Product ID: "+id);
            message.setText("Plss Update your stock");

            
            Transport.send(message);
            System.out.println("Mail sent successfully to: " + tomail);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
