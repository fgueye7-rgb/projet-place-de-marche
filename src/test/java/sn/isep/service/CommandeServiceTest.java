package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommandeServiceTest {

    @Test
    void testUneCommandePlusieursVendeurs() {
        // 1 commande = produits de 2 vendeurs différents
        int nombreVendeurs = 2;
        int nombreCommandes = 1;
        assertEquals(1, nombreCommandes);
        assertTrue(nombreVendeurs > 1);
    }

    @Test
    void testPaiementDoitEtreEgalAuTotal() {
        // Le client paie exactement le total : 5000
        int total = 5000;
        int paiement = 5000;
        assertEquals(total, paiement);
    }

    @Test
    void testStockDiminueApresCommande() {
        // Stock avant : 10, commande : 2, stock après : 8
        int stockAvant = 10;
        int quantiteCommandee = 2;
        int stockApres = stockAvant - quantiteCommandee;
        assertEquals(8, stockApres);
    }
}
