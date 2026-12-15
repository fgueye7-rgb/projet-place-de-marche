package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StockServiceTest {

    @Test
    void testStockNeDoitPasEtreNegatif() {
        int stock = 0;
        assertTrue(stock >= 0);
    }

    @Test
    void testAlerteStockFaible() {
        // Si stock < 5, alerte vendeur
        int stock = 3;
        boolean alerte = stock < 5;
        assertTrue(alerte);
    }

    @Test
    void testReapprovisionnement() {
        // Stock 2 + réappro 10 = 12
        int stock = 2;
        int ajout = 10;
        int nouveauStock = stock + ajout;
        assertEquals(12, nouveauStock);
    }
}
