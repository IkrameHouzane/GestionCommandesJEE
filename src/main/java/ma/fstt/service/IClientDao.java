package ma.fstt.service;

import ma.fstt.entities.Client;

public interface IClientDao extends IDao<Client> {
    // Exemples de méthodes supplémentaires
    Client findByEmail(String email) throws Exception;
}

