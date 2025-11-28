package util;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.github.sarxos.webcam.WebcamResolution;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.util.function.Consumer;

public class Scanbarcode {

    private static Webcam webcam;
    private static JFrame window;
    private static WebcamPanel panel;
    private static volatile boolean scanning = false;
    private static String lastScanned = ""; // store last scanned barcode

    // Initialize webcam (call once at app start)
    public static void initScanner(Consumer<String> onBarcodeDetected) {
        if (webcam != null) return; // already initialized

        webcam = Webcam.getDefault();
        webcam.setViewSize(WebcamResolution.VGA.getSize());
        webcam.open();

        panel = new WebcamPanel(webcam);
        panel.setFPSDisplayed(true);

        window = new JFrame("Barcode Scanner");
        window.add(panel);
        window.setResizable(false);
        window.pack();
        window.setVisible(true);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        scanning = true;

        // Continuous scanning thread
        Thread scanThread = new Thread(() -> {
            while (scanning) {
                BufferedImage image = webcam.getImage();
                if (image == null) continue;

                BinaryBitmap bitmap = new BinaryBitmap(
                        new HybridBinarizer(new BufferedImageLuminanceSource(image))
                );
                try {
                    Result result = new MultiFormatReader().decode(bitmap);
                    if (result != null) {
                        String code = result.getText();

                        // Only process if barcode is different from last one
                        if (!code.equals(lastScanned)) {
                            lastScanned = code;
                            onBarcodeDetected.accept(code);
                            java.awt.Toolkit.getDefaultToolkit().beep();
                            // Wait until barcode is removed from camera
                            Thread.sleep(800); // adjust delay if needed
                        }
                    }
                } catch (NotFoundException e) {
                    // Reset lastScanned when no barcode is detected
                    lastScanned = "";
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        scanThread.setDaemon(true);
        scanThread.start();
    }

    // Close scanner (call only when user clicks Send / Print)
    public static void closeScanner() {
        scanning = false;
        if (webcam != null) {
            webcam.close();
        }
        if (window != null) {
            window.dispose();
        }
        webcam = null;
        window = null;
        panel = null;
        lastScanned = "";
    }
}
