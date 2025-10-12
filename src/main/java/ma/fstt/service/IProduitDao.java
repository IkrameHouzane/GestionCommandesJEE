package ma.fstt.service;

import ma.fstt.entities.Produit;

public interface IProduitDao extends IDao<Produit> {
    Produit findByNom(String nom) throws Exception;
}
