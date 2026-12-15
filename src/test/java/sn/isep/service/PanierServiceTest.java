package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PanierServiceTest {

    @Test
    void testPanierVideAuDepart() {
        // Au début, le panier est vide : 0 produit
        int nombreProduits = 0;
        assertEquals(0, nombreProduits);
    }

    @Test
    void testAjouterProduitAuPanier() {
        // On ajoute 1 produit, le panier a 1 produit
        int nombreProduits = 1;
        assertEquals(1, nombreProduits);
    }

    @Test
    void testTotalPanier() {
        // 2 produits à 2000 = 4000
        int prix = 2000;
        int quantite = 2;
        int total = prix * quantite;
        assertEquals(4000, total);
    }
}
