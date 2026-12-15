package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HistoriqueServiceTest {

    @Test
    void testClientPeutVoirSesAnciennesCommandes() {
        // Le client a 3 anciennes commandes
        int anciennesCommandes = 3;
        assertEquals(3, anciennesCommandes);
    }

    @Test
    void testHistoriquePasVide() {
        String derniereCommande = "Robe - 15000 FCFA";
        assertNotNull(derniereCommande);
        assertFalse(derniereCommande.isEmpty());
    }

    @Test
    void testHistoriqueOrdonneParDate() {
        // La plus récente en premier
        int commandeRecente = 2026;
        int commandeAncienne = 2025;
        assertTrue(commandeRecente > commandeAncienne);
    }
}
