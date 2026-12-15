package sn.isep.service;
import sn.isep.dao.UtilisateurDAO;
import sn.isep.modele.*;
import sn.isep.util.PasswordUtil;

public class AuthService {
    private final UtilisateurDAO dao = new UtilisateurDAO();

    public Utilisateur inscrire(String nom, String email, String motDePasse, String telephone, Role role) throws Exception {
        if (dao.trouverParEmail(email) != null) throw new Exception("Email déjà utilisé");
        Utilisateur u = new Utilisateur();
        u.setNom(nom); u.setEmail(email);
        u.setMotDePasseHash(PasswordUtil.hash(motDePasse));
        u.setTelephone(telephone); u.setRole(role);
        dao.creer(u);
        return u;
    }

    public Utilisateur connecter(String email, String motDePasse) throws Exception {
        Utilisateur u = dao.trouverParEmail(email);
        if (u == null) throw new Exception("Email introuvable");
        if (!PasswordUtil.verifier(motDePasse, u.getMotDePasseHash())) throw new Exception("Mot de passe incorrect");
        return u;
    }
}