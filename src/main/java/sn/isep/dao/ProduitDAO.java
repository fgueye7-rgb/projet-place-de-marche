package sn.isep.dao;

import sn.isep.modele.Produit;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {

    public void creer(Produit p) throws SQLException {
        String sql = "INSERT INTO produit (nom, description, marque, categorie_id) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getMarque());
            ps.setLong(4, p.getCategorieId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getLong(1));
            }
        }
    }

    public Produit trouverParId(long id) throws SQLException {
        String sql = "SELECT * FROM produit WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Produit> listerTous() throws SQLException {
        List<Produit> list = new ArrayList<>();
        String sql = "SELECT * FROM produit";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public List<Produit> rechercherParNom(String motCle) throws SQLException {
        List<Produit> list = new ArrayList<>();
        String sql = "SELECT * FROM produit WHERE LOWER(nom) LIKE ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + motCle.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public List<Produit> listerParCategorie(long categorieId) throws SQLException {
        List<Produit> list = new ArrayList<>();
        String sql = "SELECT * FROM produit WHERE categorie_id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, categorieId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public void mettreAJour(Produit p) throws SQLException {
        String sql = "UPDATE produit SET nom=?, description=?, marque=?, categorie_id=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getMarque());
            ps.setLong(4, p.getCategorieId());
            ps.setLong(5, p.getId());
            ps.executeUpdate();
        }
    }

    public void supprimer(long id) throws SQLException {
        String sql = "DELETE FROM produit WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    private Produit map(ResultSet rs) throws SQLException {
        Produit p = new Produit();
        p.setId(rs.getLong("id"));
        p.setNom(rs.getString("nom"));
        p.setDescription(rs.getString("description"));
        p.setMarque(rs.getString("marque"));
        p.setCategorieId(rs.getLong("categorie_id"));
        return p;
    }
}