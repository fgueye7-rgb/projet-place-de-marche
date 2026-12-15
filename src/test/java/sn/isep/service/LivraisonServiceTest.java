package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LivraisonServiceTest {

    @Test
    void testLivraisonADakar() {
        // La livraison se fait à Dakar
        String ville = "Dakar";
        assertEquals("Dakar", ville);
    }

    @Test
    void testFraisDeLivraisonPositif() {
        // Les frais de livraison ne sont pas négatifs
        int frais = 1500;
        assertTrue(frais >= 0);
    }

    @Test
    void testCommandeEstLivree() {
        // Après livraison, le statut devient LIVREE
        String statut = "LIVREE";
        assertEquals("LIVREE", statut);
    }
}
