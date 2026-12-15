package sn.isep.dao;

import sn.isep.modele.Boutique;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BoutiqueDAO {

    public void creer(Boutique b) throws SQLException {
        String sql = "INSERT INTO boutique (nom, description, vendeur_id, statut) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.getNom());
            ps.setString(2, b.getDescription());
            ps.setLong(3, b.getVendeurId());
            ps.setString(4, b.getStatut());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) b.setId(rs.getLong(1));
            }
        }
    }

    public Boutique trouverParId(long id) throws SQLException {
        String sql = "SELECT * FROM boutique WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Boutique> listerParVendeur(long vendeurId) throws SQLException {
        List<Boutique> list = new ArrayList<>();
        String sql = "SELECT * FROM boutique WHERE vendeur_id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, vendeurId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public List<Boutique> listerToutes() throws SQLException {
        List<Boutique> list = new ArrayList<>();
        String sql = "SELECT * FROM boutique";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public void changerStatut(long id, String statut) throws SQLException {
        String sql = "UPDATE boutique SET statut = ? WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, statut);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    public void mettreAJour(Boutique b) throws SQLException {
        String sql = "UPDATE boutique SET nom=?, description=?, statut=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getNom());
            ps.setString(2, b.getDescription());
            ps.setString(3, b.getStatut());
            ps.setLong(4, b.getId());
            ps.executeUpdate();
        }
    }

    private Boutique map(ResultSet rs) throws SQLException {
        Boutique b = new Boutique();
        b.setId(rs.getLong("id"));
        b.setNom(rs.getString("nom"));
        b.setDescription(rs.getString("description"));
        b.setVendeurId(rs.getLong("vendeur_id"));
        b.setStatut(rs.getString("statut"));
        return b;
    }
    public void modifierStatut(Long id, String statut) throws SQLException {
    String sql = "UPDATE boutique SET statut = ? WHERE id = ?";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, statut);
        ps.setLong(2, id);
        ps.executeUpdate();
    }
}
}