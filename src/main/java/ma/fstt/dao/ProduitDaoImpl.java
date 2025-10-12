package ma.fstt.dao;

import jakarta.enterprise.context.ApplicationScoped;
import ma.fstt.dao.utils.DatabaseConnection;
import ma.fstt.entities.Produit;
import ma.fstt.service.IProduitDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ProduitDaoImpl implements IProduitDao {

    public ProduitDaoImpl() {
        // constructeur par défaut
    }

    @Override
    public void create(Produit produit) throws SQLException {
        String sql = "INSERT INTO produit (nom, prix, stock) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, produit.getNom());
            preparedStatement.setDouble(2, produit.getPrix());
            preparedStatement.setInt(3, produit.getStock());
            preparedStatement.executeUpdate();

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    produit.setIdProduit(generatedKeys.getLong(1));
                }
            }
        }
    }

    @Override
    public void update(Produit produit) throws SQLException {
        String sql = "UPDATE produit SET nom = ?, prix = ?, stock = ? WHERE id_produit = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, produit.getNom());
            preparedStatement.setDouble(2, produit.getPrix());
            preparedStatement.setInt(3, produit.getStock());
            preparedStatement.setLong(4, produit.getIdProduit());
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM produit WHERE id_produit = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public Produit findById(Long id) throws SQLException {
        String sql = "SELECT * FROM produit WHERE id_produit = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToProduit(resultSet);
                }
            }
        }
        return null;
    }

    @Override
    public List<Produit> findAll() throws SQLException {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produit";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                produits.add(mapResultSetToProduit(resultSet));
            }
        }
        return produits;
    }

    @Override
    public Produit findByNom(String nom) throws SQLException {
        String sql = "SELECT * FROM produit WHERE nom = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, nom);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToProduit(resultSet);
                }
            }
        }
        return null;
    }

    private Produit mapResultSetToProduit(ResultSet resultSet) throws SQLException {
        Produit produit = new Produit();
        produit.setIdProduit(resultSet.getLong("id_produit"));
        produit.setNom(resultSet.getString("nom"));
        produit.setPrix(resultSet.getDouble("prix"));
        produit.setStock(resultSet.getInt("stock"));
        return produit;
    }
}
