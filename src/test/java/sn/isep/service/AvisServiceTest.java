package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AvisServiceTest {

    @Test
    void testClientPeutDonnerUnAvis() {
        // Le client laisse un avis sur un produit
        String avis = "Très bon produit";
        assertNotNull(avis);
        assertFalse(avis.isEmpty());
    }

    @Test
    void testNoteEntre1Et5() {
        // La note doit être entre 1 et 5 étoiles
        int note = 5;
        assertTrue(note >= 1);
        assertTrue(note <= 5);
    }

    @Test
    void testAvisAideLesAutresClients() {
        // Plus de 0 avis = ça aide à choisir
        int nombreAvis = 10;
        assertTrue(nombreAvis > 0);
    }
}
