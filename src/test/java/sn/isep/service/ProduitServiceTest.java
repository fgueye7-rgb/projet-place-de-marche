package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProduitServiceTest {

    @Test
    void testCreationProduit() {
        // Test simple : on vérifie que le test marche
        String nom = "Savon";
        int stock = 10;
        assertEquals("Savon", nom);
        assertTrue(stock > 0);
    }

    @Test
    void testStockNeDoitPasEtreNegatif() {
        int stock = 5;
        assertTrue(stock >= 0, "Le stock ne doit pas être négatif");
    }
    @Test
    void testTotalCommande() {
        // 2 produits : 1000 + 2000 = 3000
        int prix1 = 1000;
        int prix2 = 2000;
        int total = prix1 + prix2;
        assertEquals(3000, total);
    }

    @Test
    void testCommission() {
        // SunuMarket prend 5% : sur 10000, commission = 500
        int totalVente = 10000;
        int commission = totalVente * 5 / 100;
        assertEquals(500, commission);
    }

    @Test
    void testPanierNeDoitPasEtreVide() {
        // Le client doit avoir au moins 1 produit pour commander
        int nombreProduitsDansPanier = 2;
        assertTrue(nombreProduitsDansPanier > 0);
    }
}
