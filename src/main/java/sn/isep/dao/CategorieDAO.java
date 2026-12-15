package sn.isep.dao;

import sn.isep.modele.Categorie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieDAO {

    public void creer(Categorie cat) throws SQLException {
        String sql = "INSERT INTO categorie (nom, parent_id) VALUES (?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cat.getNom());
            if (cat.getParentId() == null) ps.setNull(2, Types.BIGINT);
            else ps.setLong(2, cat.getParentId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) cat.setId(rs.getLong(1));
            }
        }
    }

    public Categorie trouverParId(long id) throws SQLException {
        String sql = "SELECT * FROM categorie WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Categorie> listerToutes() throws SQLException {
        List<Categorie> list = new ArrayList<>();
        String sql = "SELECT * FROM categorie ORDER BY nom";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    // Sous-categories d'une categorie
    public List<Categorie> listerEnfants(long parentId) throws SQLException {
        List<Categorie> list = new ArrayList<>();
        String sql = "SELECT * FROM categorie WHERE parent_id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, parentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public void mettreAJour(Categorie cat) throws SQLException {
        String sql = "UPDATE categorie SET nom=?, parent_id=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cat.getNom());
            if (cat.getParentId() == null) ps.setNull(2, Types.BIGINT);
            else ps.setLong(2, cat.getParentId());
            ps.setLong(3, cat.getId());
            ps.executeUpdate();
        }
    }

    public void supprimer(long id) throws SQLException {
        String sql = "DELETE FROM categorie WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    private Categorie map(ResultSet rs) throws SQLException {
        Categorie cat = new Categorie();
        cat.setId(rs.getLong("id"));
        cat.setNom(rs.getString("nom"));
        long pid = rs.getLong("parent_id");
        if (rs.wasNull()) cat.setParentId(null);
        else cat.setParentId(pid);
        return cat;
    }
}