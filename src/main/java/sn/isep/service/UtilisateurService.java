package sn.isep.service;

import sn.isep.dao.UtilisateurDAO;
import sn.isep.modele.Role;
import sn.isep.modele.Utilisateur;
import sn.isep.util.PasswordUtil;
import java.sql.SQLException;

public class UtilisateurService {

    private UtilisateurDAO dao = new UtilisateurDAO();

    // EF-01 : Inscription + RG-15 : mot de passe hache
    public Utilisateur inscrire(String nom, String email, String motDePasse, String telephone) throws Exception {
        if (nom == null || nom.isBlank()) throw new Exception("Le nom est obligatoire");
        if (email == null || !email.contains("@")) throw new Exception("Email invalide");
        if (motDePasse == null || motDePasse.length() < 6) throw new Exception("Mot de passe : 6 caracteres minimum");

        // Email unique
        if (dao.trouverParEmail(email) != null) {
            throw new Exception("Cet email est deja utilise");
        }

        Utilisateur u = new Utilisateur();
        u.setNom(nom);
        u.setEmail(email);
        u.setMotDePasseHash(PasswordUtil.hash(motDePasse));
        u.setTelephone(telephone);
        u.setRole(Role.CLIENT);

        dao.creer(u);
        return u;
    }

    // EF-01 : Connexion
    public Utilisateur connecter(String email, String motDePasse) throws Exception {
        Utilisateur u = dao.trouverParEmail(email);
        if (u == null) throw new Exception("Email ou mot de passe incorrect");
       if (!PasswordUtil.verifier(motDePasse, u.getMotDePasseHash())) {
            throw new Exception("Email ou mot de passe incorrect");
        }
        return u;
    }
}
