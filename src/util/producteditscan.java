package util;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.github.sarxos.webcam.WebcamResolution;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.swing.*;
import java.awt.image.BufferedImage;

public class producteditscan {

        private String resultText ;
    public static String scanOnce() {

        String resultText = null;
        // Open webcam
        Webcam webcam = Webcam.getDefault();
        webcam.setViewSize(WebcamResolution.VGA.getSize());
        webcam.open();

        // Show webcam in a JFrame
        WebcamPanel panel = new WebcamPanel(webcam);
        panel.setFPSDisplayed(true);

        JFrame window = new JFrame("Barcode Scanner");
        window.add(panel);
        window.setResizable(false);
        window.pack();
        window.setVisible(true);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Scan loop
        while (resultText == null) {
            BufferedImage image = webcam.getImage();
            if (image == null) continue;

            BinaryBitmap bitmap = new BinaryBitmap(
                    new HybridBinarizer(new BufferedImageLuminanceSource(image))
            );
            try {
                Result result = new MultiFormatReader().decode(bitmap);
                resultText = result.getText();
            } catch (NotFoundException e) {
                // keep scanning
            }
        }

        // Close resources
        webcam.close();
        window.dispose();

        return resultText;
    }
    
}
