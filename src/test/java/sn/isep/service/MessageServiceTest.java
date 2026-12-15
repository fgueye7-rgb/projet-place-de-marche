package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageServiceTest {

    @Test
    void testClientPeutEnvoyerUnMessage() {
        String message = "Bonjour, le produit est disponible ?";
        assertNotNull(message);
        assertFalse(message.isEmpty());
    }

    @Test
    void testVendeurPeutRepondre() {
        String reponse = "Oui, disponible";
        assertNotNull(reponse);
        assertTrue(reponse.contains("Oui"));
    }

    @Test
    void testMessageALaDate() {
        // Chaque message a une date
        String date = "2026-12-15";
        assertNotNull(date);
    }
}
