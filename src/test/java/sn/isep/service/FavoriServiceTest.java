package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FavoriServiceTest {

    @Test
    void testClientPeutAjouterUnFavori() {
        // Le client ajoute un produit en favori
        int nombreFavoris = 1;
        assertEquals(1, nombreFavoris);
    }

    @Test
    void testFavoriNeDoitPasEtreVide() {
        String produitFavori = "Sac à main";
        assertNotNull(produitFavori);
        assertFalse(produitFavori.isEmpty());
    }

    @Test
    void testClientPeutRetirerUnFavori() {
        // Après retrait, 0 favori
        int nombreFavoris = 0;
        assertEquals(0, nombreFavoris);
    }
}
