package ma.fstt.web;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.entities.Produit;
import ma.fstt.service.IProduitDao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "ProduitServlet", urlPatterns = {"/produits"})
public class ProduitServlet extends HttpServlet {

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
                    deleteProduit(request, response);
                    break;
                default:
                    listProduits(request, response);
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
                    insertProduit(request, response);
                    break;
                case "update":
                    updateProduit(request, response);
                    break;
                default:
                    listProduits(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listProduits(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<Produit> listProduit = produitDao.findAll();
        request.setAttribute("listProduit", listProduit);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/produit.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/produit-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        Produit existingProduit = produitDao.findById(id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/produit-form.jsp");
        request.setAttribute("produit", existingProduit);
        dispatcher.forward(request, response);
    }

    private void insertProduit(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String nom = request.getParameter("nom");
        double prix = Double.parseDouble(request.getParameter("prix"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        Produit newProduit = new Produit(0L, nom, prix, stock);
        produitDao.create(newProduit);
        response.sendRedirect("produits?action=list");
    }

    private void updateProduit(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        String nom = request.getParameter("nom");
        double prix = Double.parseDouble(request.getParameter("prix"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        Produit produit = new Produit(id, nom, prix, stock);
        produitDao.update(produit);
        response.sendRedirect("produits?action=list");
    }

    private void deleteProduit(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        produitDao.delete(id);
        response.sendRedirect("produits?action=list");
    }
}
