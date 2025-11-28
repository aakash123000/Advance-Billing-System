
package util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class Generatebarcode {

    public static void barcodegenerater(String proid ,String name) throws IOException {
        String data = proid; // The data for the barcode
        String proname = name;
        String path = "C:\\barcode\\"+proname+".png"; // Output file path

        int width = 300;  // Barcode width
        int height = 100; // Barcode height

        Code128Writer barcodeWriter = new Code128Writer();

        BitMatrix bitMatrix = barcodeWriter.encode(data, BarcodeFormat.CODE_128, width, height);
        Path outputPath = new File(path).toPath();
        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", outputPath);
            
        
    }
}
