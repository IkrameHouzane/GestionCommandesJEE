package ma.fstt.entities;
public class LigneCommande {
    private Long idLigne;
    private Long idCommande;
    private Long idProduit;
    private int quantite;
    private double prixTotal;

    public LigneCommande() { }

    public LigneCommande(Long idLigne, Long idCommande, Long idProduit, int quantite, double prixTotal) {
        this.idLigne = idLigne;
        this.idCommande = idCommande;
        this.idProduit = idProduit;
        this.quantite = quantite;
        this.prixTotal = prixTotal;
    }

    public Long getIdLigne() {
        return idLigne;
    }

    public void setIdLigne(Long idLigne) {
        this.idLigne = idLigne;
    }

    public Long getIdCommande() {
        return idCommande;
    }

    public void setIdCommande(Long idCommande) {
        this.idCommande = idCommande;
    }

    public Long getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(Long idProduit) {
        this.idProduit = idProduit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(double prixTotal) {
        this.prixTotal = prixTotal;
    }

    @Override
    public String toString() {
        return "LigneCommande{" +
                "idLigne=" + idLigne +
                ", idCommande=" + idCommande +
                ", idProduit=" + idProduit +
                ", quantite=" + quantite +
                ", prixTotal=" + prixTotal +
                '}';
    }
}

