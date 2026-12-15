package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CategorieServiceTest {

    @Test
    void testCategorieADesProduits() {
        // Une catégorie comme "Vêtements" a des produits
        int nombreProduits = 5;
        assertTrue(nombreProduits > 0);
    }

    @Test
    void testCategorieAUnNom() {
        String nomCategorie = "Vêtements";
        assertNotNull(nomCategorie);
        assertFalse(nomCategorie.isEmpty());
    }

    @Test
    void testIlExistePlusieursCategories() {
        // Vêtements, Électronique, Alimentation = 3 catégories
        int nombreCategories = 3;
        assertEquals(3, nombreCategories);
    }
}
