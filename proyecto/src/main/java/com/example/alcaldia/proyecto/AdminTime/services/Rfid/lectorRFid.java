package com.example.alcaldia.proyecto.AdminTime.services.Rfid;

import com.example.alcaldia.proyecto.AdminTime.Controladores.MenuAdminController;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import javax.smartcardio.*;

@Service
public class lectorRFid {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostConstruct
    public void iniciar() {
        new Thread(() -> {
            try {
                leerTarjetas();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void leerTarjetas() throws Exception {

        TerminalFactory factory = TerminalFactory.getDefault();
        CardTerminal terminal = factory.terminals().list().get(0);

        while (true) {

            terminal.waitForCardPresent(0);

            Card card = terminal.connect("*");
            CardChannel channel = card.getBasicChannel();

            CommandAPDU command = new CommandAPDU(
                    new byte[]{(byte)0xFF, (byte)0xCA, 0x00, 0x00, 0x00}
            );

            ResponseAPDU response = channel.transmit(command);

            String uid = bytesToHex(response.getData());
            MenuAdminController.rfid(uid);
            System.out.println("UID: " + uid);

            // 🔥 AQUÍ LO ENVÍAS AL FRONTEND
            messagingTemplate.convertAndSend("/topic/rfid", uid);

            card.disconnect(false);
            terminal.waitForCardAbsent(0);
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for(byte b : bytes){
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
