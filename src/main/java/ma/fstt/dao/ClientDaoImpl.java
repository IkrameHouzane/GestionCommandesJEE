package ma.fstt.dao;

import ma.fstt.dao.utils.DatabaseConnection;
import ma.fstt.entities.Client;
import ma.fstt.service.IClientDao;

import jakarta.enterprise.context.ApplicationScoped;//Annotation CDI : dit à Jakarta EE de créer UNE SEULE instance de cette classe pour toute l'application
import java.sql.Connection;//Représente la connexion à la base de données
import java.sql.PreparedStatement;
import java.sql.ResultSet;//Contient les résultats d'une requête SELECT
import java.sql.SQLException;//Type d'erreur spécifique aux bases de données (connexion perdue, table inexistante, etc.)
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ClientDaoImpl implements IClientDao {

    public ClientDaoImpl() {
        // constructeur par défaut
    }

    @Override
    public void create(Client client) throws SQLException {
        //La Requête SQL
        String sql = "INSERT INTO client (nom, email, adresse) VALUES (?, ?, ?)";
        //Connexion et Préparation
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, client.getNom());
            preparedStatement.setString(2, client.getEmail());
            preparedStatement.setString(3, client.getAdresse());
            preparedStatement.executeUpdate();

            // Récupérer l'ID Généré: on avait mis Statement.RETURN_GENERATED_KEYS
            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    client.setIdClient(generatedKeys.getLong(1));
                }
            }
        }
    }

    @Override
    public void update(Client client) throws SQLException {
        String sql = "UPDATE client SET nom = ?, email = ?, adresse = ? WHERE id_client = ?";
        //Contrairement à create, on ne récupère pas d'ID généré car :
        //Le client existe déjà
        //Son ID ne change pas (ligne 52)
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, client.getNom());
            preparedStatement.setString(2, client.getEmail());
            preparedStatement.setString(3, client.getAdresse());
            preparedStatement.setLong(4, client.getIdClient());
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM client WHERE id_client = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public Client findById(Long id) throws SQLException {
        String sql = "SELECT * FROM client WHERE id_client = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToClient(resultSet);
                }
            }
        }
        return null;//si aucun client trouvé
    }

    @Override
    public List<Client> findAll() throws SQLException {
        List<Client> clients = new ArrayList<>();//Création de la liste vide
        String sql = "SELECT * FROM client";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             Statement statement = connection.createStatement(); //Pas de placeholders ? dans la requête / Pas besoin de PreparedStatement
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                clients.add(mapResultSetToClient(resultSet));
            }
        }
        return clients;
    }

    @Override
    public Client findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM client WHERE email = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, email);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToClient(resultSet);
                }
            }
        }
        return null;
    }

    // Méthode Helper
    private Client mapResultSetToClient(ResultSet resultSet) throws SQLException {
        Client client = new Client();
        client.setIdClient(resultSet.getLong("id_client"));
        client.setNom(resultSet.getString("nom"));
        client.setEmail(resultSet.getString("email"));
        client.setAdresse(resultSet.getString("adresse"));
        return client;
    }
}
