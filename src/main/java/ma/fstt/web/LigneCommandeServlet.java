package ma.fstt.web;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.entities.Commande;
import ma.fstt.entities.LigneCommande;
import ma.fstt.entities.Produit;
import ma.fstt.service.ICommandeDao;
import ma.fstt.service.ILigneCommandeDao;
import ma.fstt.service.IProduitDao;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "LigneCommandeServlet", urlPatterns = {"/lignes_commande"})
public class LigneCommandeServlet extends HttpServlet {

    @Inject
    private ILigneCommandeDao ligneCommandeDao;
    @Inject
    private ICommandeDao commandeDao;
    @Inject
    private IProduitDao produitDao;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteLigneCommande(request, response);
                    break;
                default:
                    listLignesCommande(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "insert":
                    insertLigneCommande(request, response);
                    break;
                case "update":
                    updateLigneCommande(request, response);
                    break;
                default:
                    listLignesCommande(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listLignesCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<LigneCommande> listLigneCommande = ligneCommandeDao.findAll();
        request.setAttribute("listLigneCommande", listLigneCommande);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ligne-commande.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<Commande> listCommande = commandeDao.findAll();
        List<Produit> listProduit = produitDao.findAll();
        request.setAttribute("listCommande", listCommande);
        request.setAttribute("listProduit", listProduit);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ligne-commande-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        LigneCommande existingLigne = ligneCommandeDao.findById(id);
        List<Commande> listCommande = commandeDao.findAll();
        List<Produit> listProduit = produitDao.findAll();
        request.setAttribute("ligneCommande", existingLigne);
        request.setAttribute("listCommande", listCommande);
        request.setAttribute("listProduit", listProduit);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ligne-commande-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertLigneCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long idCommande = Long.parseLong(request.getParameter("commande"));
        Long idProduit = Long.parseLong(request.getParameter("produit"));
        int quantite = Integer.parseInt(request.getParameter("quantite"));

        Produit produit = produitDao.findById(idProduit);

        // Stock check
        if (quantite > produit.getStock()) {
            request.setAttribute("errorMessage", "Stock insuffisant ! Stock disponible : " + produit.getStock());
            showNewForm(request, response);
            return;
        }

        // Price calculation
        double prixTotal = quantite * produit.getPrix();

        // Create LigneCommande
        LigneCommande newLigne = new LigneCommande(0L, idCommande, idProduit, quantite, prixTotal);
        ligneCommandeDao.create(newLigne);

        // Update stock
        produit.setStock(produit.getStock() - quantite);
        produitDao.update(produit);

        response.sendRedirect("lignes_commande?action=list");
    }

    private void updateLigneCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        int newQuantite = Integer.parseInt(request.getParameter("quantite"));

        LigneCommande ligne = ligneCommandeDao.findById(id);
        Produit produit = produitDao.findById(ligne.getIdProduit());

        int quantiteDiff = newQuantite - ligne.getQuantite();

        // Stock check
        if (quantiteDiff > produit.getStock()) {
            request.setAttribute("errorMessage", "Stock insuffisant ! Stock disponible : " + produit.getStock());
            request.setAttribute("ligneCommande", ligne); // renvoyer l'objet pour pré-remplir le formulaire
            showEditForm(request, response);
            return;
        }

        // Price calculation
        double newPrixTotal = newQuantite * produit.getPrix();

        // Update LigneCommande
        ligne.setQuantite(newQuantite);
        ligne.setPrixTotal(newPrixTotal);
        ligneCommandeDao.update(ligne);

        // Update stock
        produit.setStock(produit.getStock() - quantiteDiff);
        produitDao.update(produit);

        response.sendRedirect("lignes_commande?action=list");
    }

    private void deleteLigneCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));

        LigneCommande ligne = ligneCommandeDao.findById(id);
        if (ligne != null) {
            Produit produit = produitDao.findById(ligne.getIdProduit());

            // Restore stock
            produit.setStock(produit.getStock() + ligne.getQuantite());
            produitDao.update(produit);

            // Delete LigneCommande
            ligneCommandeDao.delete(id);
        }

        response.sendRedirect("lignes_commande?action=list");
    }
}

