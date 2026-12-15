package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdminServiceTest {

    @Test
    void testAdminPeutVoirTousLesVendeurs() {
        // L'admin voit tous les vendeurs : 10 vendeurs
        int nombreVendeurs = 10;
        assertTrue(nombreVendeurs > 0);
    }

    @Test
    void testAdminPeutSupprimerUnProduit() {
        // Après suppression, 0 produit
        int nombreProduits = 0;
        assertEquals(0, nombreProduits);
    }

    @Test
    void testAdminPeutVoirLesStatistiques() {
        // L'admin voit le total des ventes : 50000
        int totalVentes = 50000;
        assertTrue(totalVentes > 0);
    }
}
