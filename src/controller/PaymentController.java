package controller;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ResourceBundle;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import model.paymentmodel;

public class PaymentController implements Initializable {

    @FXML
    private ImageView qrImage;

    private paymentmodel model;  // store the data from Billing screen

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // DO NOT READ ANY DATA HERE
    }

    public void setPaymentData(paymentmodel mo) {
        this.model = mo;

        try {
            double amount = Double.parseDouble(model.getGrantrate());
            String upiId = "9543845491@ptaxis";
            String name = "AAKASH MART...";
            String orderId = model.getOrderid();

            String upiUri = buildUpiUri(upiId, name, orderId, amount, "Billing Payment");

            BufferedImage bufferedImage = generateQRImage(upiUri, 500, 500);
            qrImage.setImage(SwingFXUtils.toFXImage(bufferedImage, null));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String buildUpiUri(String vpa, String name, String orderId, double amount, String note) throws Exception {
        return "upi://pay?pa=" + URLEncoder.encode(vpa, "UTF-8") +
               "&pn=" + URLEncoder.encode(name, "UTF-8") +
               "&tr=" + URLEncoder.encode(orderId, "UTF-8") +
               "&tn=" + URLEncoder.encode(note, "UTF-8") +
               "&am=" + URLEncoder.encode(String.format("%.2f", amount), "UTF-8") +
               "&cu=INR";
    }

    private BufferedImage generateQRImage(String text, int width, int height) throws Exception {
        BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height);
        return MatrixToImageWriter.toBufferedImage(bitMatrix);
    }
}