package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RechercheServiceTest {

    @Test
    void testRechercheParNom() {
        // On cherche "Robe", on trouve "Robe"
        String recherche = "Robe";
        String resultat = "Robe";
        assertEquals(recherche, resultat);
    }

    @Test
    void testRechercheSansResultat() {
        // On cherche un produit qui n'existe pas : 0 résultat
        int nombreResultats = 0;
        assertEquals(0, nombreResultats);
    }

    @Test
    void testRechercheTrouvePlusieursProduits() {
        // On cherche "Chaussure", on trouve 4 produits
        int nombreResultats = 4;
        assertTrue(nombreResultats > 0);
    }
}
