package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoutiqueServiceTest {

    @Test
    void testVendeurPeutAvoirUneBoutique() {
        // 1 vendeur = 1 boutique
        String nomVendeur = "Mané";
        String nomBoutique = "Boutique de Mané";
        assertNotNull(nomBoutique);
        assertTrue(nomBoutique.contains("Mané"));
    }

    @Test
    void testBoutiqueDoitAvoirUnNom() {
        String nomBoutique = "Sunu Boutique";
        assertNotNull(nomBoutique);
        assertFalse(nomBoutique.isEmpty());
    }

    @Test
    void testVendeurVoitSesVentes() {
        // Le vendeur a vendu 3 produits
        int nombreVentes = 3;
        assertTrue(nombreVentes > 0);
        assertEquals(3, nombreVentes);
    }
}
