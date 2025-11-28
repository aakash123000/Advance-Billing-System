package util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.File;
import java.util.Properties;
import javafx.scene.control.Alert;

public class Billmailsender {

    public void billsender(String billno, String cusemailid) {

        final String username = "aakashsaravanan2005@gmail.com";   // Your Gmail
        final String password = "oxyc mief ndgy ijcz";             // App Password

        String path = "C:\\bills\\"+billno+".png";             // Bill Image Path

        // SMTP Properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");   // IMPORTANT FIX
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");

        // Mail Session
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // Create Email
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(cusemailid));

            message.setSubject("We Loved Having You Here – Come Back Soon! ✨🎉");

            // Email Body
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(
                    "Thank you for shopping with us!\n\n"
                    + "Your bill is attached below.\n"
                    + "Please download and check it.\n\n"
                    + "Have a wonderful day! 😊"
            );

            // Attachment
            MimeBodyPart attachPart = new MimeBodyPart();
            File file = new File(path);

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);

            if (file.exists()) {
                attachPart.attachFile(file);
                multipart.addBodyPart(attachPart);
            } else {
                System.out.println("⚠ Bill image not found: " + path);
            }

            message.setContent(multipart);

            // Send Email
            Transport.send(message);

            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("✅ Bill Email Sent Successfully!");
            al.setHeaderText("send Sucessfully....!!");
            al.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Email sending failed!");
        }
    }
}
