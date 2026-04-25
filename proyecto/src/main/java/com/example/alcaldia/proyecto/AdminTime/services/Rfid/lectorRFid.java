package com.example.alcaldia.proyecto.AdminTime.services.Rfid;

import com.example.alcaldia.proyecto.AdminTime.Controladores.ControllerRfid;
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
        new Thread(this::ciclo).start();
    }

    public void ciclo() {
        while (true) {
            try {
                ejecutarLectura();
            } catch (Exception e) {
                System.out.println("Error general:");
                e.printStackTrace();
                dormir(2000);
            }
        }
    }

    private void ejecutarLectura() throws Exception {

        TerminalFactory factory = TerminalFactory.getDefault();

        // 🔥 Validar lector
        if (factory.terminals().list().isEmpty()) {
            System.out.println("No hay lector conectado");
            dormir(2000);
            return;
        }

        CardTerminal terminal = factory.terminals().list().get(0);

        try {
            terminal.waitForCardPresent(0);

            Card card = terminal.connect("*");
            CardChannel channel = card.getBasicChannel();

            CommandAPDU command = new CommandAPDU(
                    new byte[]{(byte) 0xFF, (byte) 0xCA, 0x00, 0x00, 0x00}
            );

            ResponseAPDU response = channel.transmit(command);

            if (response.getSW() == 0x9000) {
                String uid = bytesToHex(response.getData());

                if (uid != null && !uid.isEmpty()) {
                    System.out.println("UID: " + uid);

                    ControllerRfid rfid = new ControllerRfid();
                    rfid.guardarAsistencia(uid);
                    messagingTemplate.convertAndSend("/topic/rfid", uid);
                } else {
                    System.out.println("No se leyó correctamente");
                }
            } else {
                System.out.println("Respuesta inválida");
            }

            card.disconnect(false);
            terminal.waitForCardAbsent(0);

        } catch (CardException e) {
            System.out.println("Error, reintentando...");
            e.printStackTrace();
            dormir(1000);
        }
    }

    private void dormir(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
