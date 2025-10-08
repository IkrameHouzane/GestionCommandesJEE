package ma.fstt.service;

import ma.fstt.entities.Commande;
import java.util.List;

public interface ICommandeDao extends IDao<Commande> {
    // Trouver toutes les commandes d’un client
    List<Commande> findByClientId(Long idClient) throws Exception;
}

