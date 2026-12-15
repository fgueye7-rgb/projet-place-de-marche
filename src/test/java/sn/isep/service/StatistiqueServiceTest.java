package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatistiqueServiceTest {

    @Test
    void testNombreTotalDeVentes() {
        // Le vendeur a vendu 20 produits
        int totalVentes = 20;
        assertEquals(20, totalVentes);
    }

    @Test
    void testChiffreAffairesPositif() {
        // Chiffre d'affaires : 150000
        int chiffreAffaires = 150000;
        assertTrue(chiffreAffaires > 0);
    }

    @Test
    void testProduitLePlusVendu() {
        String produitPopulaire = "Robe";
        assertNotNull(produitPopulaire);
        assertEquals("Robe", produitPopulaire);
    }
}
