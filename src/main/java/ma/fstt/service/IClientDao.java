package ma.fstt.service;

import ma.fstt.entities.Client;

public interface IClientDao extends IDao<Client> {
    Client findByEmail(String email) throws Exception;
}

