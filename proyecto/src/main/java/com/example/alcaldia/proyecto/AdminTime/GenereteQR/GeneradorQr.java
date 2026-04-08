package com.example.alcaldia.proyecto.AdminTime.GenereteQR;

import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.nio.file.FileSystems;
import java.nio.file.Path;

public class GeneradorQr {

    public Path generadorQr(Usuarios us) throws Exception{

        ObjectMapper obj = new ObjectMapper();

        String Json = obj.writeValueAsString(us);

        QRCodeWriter qr = new QRCodeWriter();

        BitMatrix bit = qr.encode(Json, BarcodeFormat.QR_CODE, 200,200);

        Path pa = FileSystems.getDefault()
                .getPath("C:\\Users\\IF503\\OneDrive\\Documentos\\QRS\\%s.png",us.getNombreCompleto());
        MatrixToImageWriter.writeToPath(bit,"PNG", pa);

        return pa;
    }
}
