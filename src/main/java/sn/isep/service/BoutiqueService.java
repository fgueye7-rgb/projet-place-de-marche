package sn.isep.service;

import sn.isep.modele.Boutique;

public class BoutiqueService {

    // EF-02 : Demande d'ouverture de boutique
    public Boutique demanderOuverture(Long vendeurId, String nom, String description) throws Exception {
        if (nom == null || nom.isBlank()) throw new Exception("Le nom de la boutique est obligatoire");
        if (vendeurId == null) throw new Exception("Vendeur obligatoire");

        Boutique b = new Boutique();
        b.setVendeurId(vendeurId);
        b.setNom(nom);
        b.setDescription(description);
        b.setStatut("EN_ATTENTE"); // En attente de validation par l'admin
        return b;
    }

    // EF-03 : Admin valide la boutique
    public void valider(Boutique b) {
        b.setStatut("VALIDEE");
    }

    // EF-03 : Admin suspend la boutique
    public void suspendre(Boutique b) {
        b.setStatut("SUSPENDUE");
    }

    // RG-01 : Seule une boutique VALIDEE peut publier des offres
    public boolean peutPublier(Boutique b) {
        return b != null && "VALIDEE".equals(b.getStatut());
    }

    // RG-01 : Si on suspend, on doit desactiver ses offres (verifie dans l'UI)
    public boolean estSuspendue(Boutique b) {
        return b != null && "SUSPENDUE".equals(b.getStatut());
    }
}
