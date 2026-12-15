package sn.isep.dao;
import sn.isep.modele.*;
import java.sql.*;
public class UtilisateurDAO {
    public void creer(Utilisateur u) throws SQLException {
        String sql = "INSERT INTO utilisateurs(nom,email,mot_de_passe_hash,telephone,role) VALUES(?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMotDePasseHash());
            ps.setString(4, u.getTelephone());
            ps.setString(5, u.getRole().name());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) u.setId(rs.getLong(1));
            }
        }
    }
    public Utilisateur trouverParEmail(String email) throws SQLException {
        String sql = "SELECT * FROM utilisateurs WHERE email=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Utilisateur u = new Utilisateur();
                    u.setId(rs.getLong("id"));
                    u.setNom(rs.getString("nom"));
                    u.setEmail(rs.getString("email"));
                    u.setMotDePasseHash(rs.getString("mot_de_passe_hash"));
                    u.setTelephone(rs.getString("telephone"));
                    u.setRole(Role.valueOf(rs.getString("role")));
                    return u;
                }
            }
        }
        return null;
    }
}