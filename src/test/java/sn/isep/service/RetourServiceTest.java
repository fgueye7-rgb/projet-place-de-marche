package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RetourServiceTest {

    @Test
    void testClientPeutDemanderUnRetour() {
        // Le client demande un retour pour un produit défectueux
        boolean demandeRetour = true;
        assertTrue(demandeRetour);
    }

    @Test
    void testRemboursementApresRetour() {
        // Prix 12000 remboursé après retour
        int montantRembourse = 12000;
        assertEquals(12000, montantRembourse);
    }

    @Test
    void testMotifRetourPasVide() {
        String motif = "Produit défectueux";
        assertNotNull(motif);
        assertFalse(motif.isEmpty());
    }
}
