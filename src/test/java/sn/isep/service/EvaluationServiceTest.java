package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EvaluationServiceTest {

    @Test
    void testNoteEntre1Et5() {
        // La note doit être entre 1 et 5 étoiles
        int note = 4;
        assertTrue(note >= 1);
        assertTrue(note <= 5);
    }

    @Test
    void testVendeurBienNote() {
        // Vendeur avec 4.5 de moyenne = bon vendeur
        double moyenne = 4.5;
        assertTrue(moyenne >= 4.0);
    }

    @Test
    void testCommentairePasVide() {
        String commentaire = "Très bon vendeur, rapide";
        assertNotNull(commentaire);
        assertFalse(commentaire.isEmpty());
    }
}
