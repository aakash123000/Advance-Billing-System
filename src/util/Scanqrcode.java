
package util;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.github.sarxos.webcam.WebcamResolution;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;


public class Scanqrcode {
    
    public static String scanqrcode() {

    String resultText = null;  // every scan fresh ah start

    Webcam webcam = Webcam.getDefault();
    webcam.setViewSize(WebcamResolution.VGA.getSize());

    JFrame window = new JFrame("Barcode Scanner");
    WebcamPanel panel = new WebcamPanel(webcam);
    panel.setFPSDisplayed(true);

    window.add(panel);
    window.setResizable(false);
    window.pack();
    window.setVisible(true);
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    while (resultText == null) {
        BufferedImage image = webcam.getImage();
        if (image == null) continue;

        BinaryBitmap bitmap = new BinaryBitmap(
                new HybridBinarizer(new BufferedImageLuminanceSource(image))
        );

        try {
            Result result = new MultiFormatReader().decode(bitmap);
            resultText = result.getText();

        } catch (NotFoundException e) { }
    }

    webcam.close();
    window.dispose();

    // RETURN and CLEAR
    String temp = resultText;
    resultText = null;     // Next scan fresh ah start
    return temp;
}

}
