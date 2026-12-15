package sn.isep.ui;

import sn.isep.dao.*;
import sn.isep.modele.*;
import sn.isep.service.*;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UtilisateurService utilisateurService = new UtilisateurService();
        ProduitDAO produitDAO = new ProduitDAO();
        OffreDAO offreDAO = new OffreDAO();
        CategorieDAO categorieDAO = new CategorieDAO();
BoutiqueDAO boutiqueDAO = new BoutiqueDAO();
        System.out.println("======================================");
        System.out.println("  MARKETPLACE - ISEP DAKAR");
        System.out.println("======================================");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Inscription");
            System.out.println("2. Connexion");
            System.out.println("3. Voir le catalogue");
            System.out.println("4. Voir les categories");
            System.out.println("5. Rechercher un produit");
            System.out.println("6. Ajouter un produit");
            System.out.println("7. Ouvrir une boutique");
            System.out.println("8. Valider une boutique (Admin)");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            String choix = sc.nextLine();

            try {
                if (choix.equals("1")) {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Email : ");
                    String email = sc.nextLine();
                    System.out.print("Mot de passe : ");
                    String mdp = sc.nextLine();
                    System.out.print("Telephone : ");
                    String tel = sc.nextLine();
                    Utilisateur u = utilisateurService.inscrire(nom, email, mdp, tel);
                    System.out.println("Bravo ! Compte cree, id = " + u.getId());
                } else if (choix.equals("2")) {
                    System.out.print("Email : ");
                    String email = sc.nextLine();
                    System.out.print("Mot de passe : ");
                    String mdp = sc.nextLine();
                    Utilisateur u = utilisateurService.connecter(email, mdp);
                    System.out.println("Bienvenue " + u.getNom());
                } else if (choix.equals("3")) {
                    System.out.println("\n--- CATALOGUE ---");
                    for (Produit p : produitDAO.listerTous()) {
                        System.out.println(p.getId() + " - " + p.getNom() + " | " + p.getMarque() + " | " + p.getDescription());
                    }
                    System.out.println("\n--- OFFRES ACTIVES ---");
                    for (Offre o : offreDAO.listerActives()) {
                        System.out.println("Offre " + o.getId() + " - Produit " + o.getProduitId() + " - Prix " + o.getPrix() + " - Stock " + o.getStock());
                    }
                } else if (choix.equals("4")) {
                    System.out.println("\n--- CATEGORIES ---");
                    for (Categorie c : categorieDAO.listerToutes()) {
                        System.out.println(c.getId() + " - " + c.getNom());
                    }
                    } else if (choix.equals("5")) {
    System.out.print("Mot a rechercher : ");
    String mot = sc.nextLine().toLowerCase();
    System.out.println("\n--- RESULTATS ---");
    boolean trouve = false;
    for (Produit p : produitDAO.listerTous()) {
        if (p.getNom().toLowerCase().contains(mot)) {
            System.out.println(p.getId() + " - " + p.getNom() + " | " + p.getMarque() + " | " + p.getDescription());
            trouve = true;
        }
    }
    if (!trouve) {
        System.out.println("Aucun produit trouve.");
    }
    } else if (choix.equals("6")) {
    System.out.print("Nom du produit : ");
    String nom = sc.nextLine();
    System.out.print("Marque : ");
    String marque = sc.nextLine();
    System.out.print("Description : ");
    String desc = sc.nextLine();
    System.out.print("ID Categorie (1=Telephones, 2=Ordinateurs) : ");
    Long catId = Long.parseLong(sc.nextLine());
    Produit nouveau = new Produit();
    nouveau.setNom(nom);
    nouveau.setMarque(marque);
    nouveau.setDescription(desc);
    nouveau.setCategorieId(catId);
    produitDAO.creer(nouveau);
    System.out.println("Produit ajoute !");
    } else if (choix.equals("7")) {
    System.out.print("ID Vendeur (ton ID utilisateur) : ");
    Long vendeurId = Long.parseLong(sc.nextLine());
    System.out.print("Nom de la boutique : ");
    String nomBoutique = sc.nextLine();
    System.out.print("Description : ");
    String descBoutique = sc.nextLine();
    Boutique b = new Boutique();
    b.setVendeurId(vendeurId);
    b.setNom(nomBoutique);
    b.setDescription(descBoutique);
    b.setStatut("EN_ATTENTE");
    boutiqueDAO.creer(b);
    System.out.println("Demande de boutique envoyee ! En attente de validation.");
    } else if (choix.equals("8")) {
    System.out.print("ID de la boutique a valider : ");
    Long idBoutique = Long.parseLong(sc.nextLine());
    boutiqueDAO.modifierStatut(idBoutique, "VALIDEE");
    System.out.println("Boutique validee !");
                } else if (choix.equals("0")) {
                    System.out.println("Au revoir !");
                    break;
                } else {
                    System.out.println("Choix invalide.");
                }
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        sc.close();
    }
}