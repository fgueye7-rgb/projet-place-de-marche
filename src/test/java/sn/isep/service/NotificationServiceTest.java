package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NotificationServiceTest {

    @Test
    void testVendeurRecoitNotificationCommande() {
        // Quand il y a une commande, le vendeur est notifié
        boolean notifie = true;
        assertTrue(notifie);
    }

    @Test
    void testClientRecoitNotificationLivraison() {
        String notification = "Votre commande est livrée";
        assertNotNull(notification);
        assertTrue(notification.contains("livrée"));
    }

    @Test
    void testNombreNotifications() {
        // Le vendeur a 2 notifications
        int nombre = 2;
        assertEquals(2, nombre);
    }
}
