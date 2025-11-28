package util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class Generateqrcode 
{
    public void generateqrcode(String cusid, String name,String email) throws Exception 
    {
        String data = cusid;
        String path = "C:\\qrcode\\"+name+".png";
        QRCodeWriter qrWriter = new QRCodeWriter();
        BitMatrix matrix = qrWriter.encode(data, BarcodeFormat.QR_CODE, 300, 300);
        Path filePath = FileSystems.getDefault().getPath(path);
        MatrixToImageWriter.writeToPath(matrix, "PNG", filePath);
        
        util.Mailsender obj = new util.Mailsender();
        obj.emailsend( name, email, path);
    }
}