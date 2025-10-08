package ma.fstt.service;

import ma.fstt.entities.LigneCommande;
import java.util.List;

public interface ILigneCommandeDao extends IDao<LigneCommande> {
    // Trouver les lignes d’une commande donnée
    List<LigneCommande> findByCommandeId(Long idCommande) throws Exception;
}
