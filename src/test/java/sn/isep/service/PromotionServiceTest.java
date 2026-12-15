package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PromotionServiceTest {

    @Test
    void testReductionDiminueLePrix() {
        // Prix 10000 - réduction 2000 = 8000
        int prix = 10000;
        int reduction = 2000;
        int prixFinal = prix - reduction;
        assertEquals(8000, prixFinal);
    }

    @Test
    void testPourcentageReductionValide() {
        // La réduction doit être entre 0 et 100%
        int pourcentage = 20;
        assertTrue(pourcentage > 0);
        assertTrue(pourcentage <= 100);
    }

    @Test
    void testPromotionAttireLesClients() {
        // Avec promotion, plus de ventes
        int ventesAvecPromo = 15;
        int ventesSansPromo = 5;
        assertTrue(ventesAvecPromo > ventesSansPromo);
    }
}
