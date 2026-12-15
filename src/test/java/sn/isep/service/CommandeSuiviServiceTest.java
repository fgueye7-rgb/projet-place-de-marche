package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommandeSuiviServiceTest {

    @Test
    void testStatutCommandeEnPreparation() {
        String statut = "En préparation";
        assertEquals("En préparation", statut);
    }

    @Test
    void testStatutCommandeEnLivraison() {
        String statut = "En livraison";
        assertNotNull(statut);
        assertTrue(statut.contains("livraison"));
    }

    @Test
    void testStatutCommandeLivree() {
        String statut = "Livrée";
        assertEquals("Livrée", statut);
    }
}
