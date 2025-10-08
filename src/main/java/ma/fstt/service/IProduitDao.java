package ma.fstt.service;

import ma.fstt.entities.Produit;

public interface IProduitDao extends IDao<Produit> {
    // Exemple de méthode spécifique : rechercher un produit par nom
    Produit findByNom(String nom) throws Exception;
}
