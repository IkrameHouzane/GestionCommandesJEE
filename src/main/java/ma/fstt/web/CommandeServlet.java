package ma.fstt.web;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.entities.Client;
import ma.fstt.entities.Commande;
import ma.fstt.service.IClientDao;
import ma.fstt.service.ICommandeDao;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "CommandeServlet", urlPatterns = {"/commandes"})
public class CommandeServlet extends HttpServlet {

    @Inject
    private ICommandeDao commandeDao;
    @Inject
    private IClientDao clientDao;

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
                    deleteCommande(request, response);
                    break;
                default:
                    listCommandes(request, response);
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
                    insertCommande(request, response);
                    break;
                case "update":
                    updateCommande(request, response);
                    break;
                default:
                    listCommandes(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listCommandes(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String idClientParam = request.getParameter("id_client");
        List<Commande> listCommande;

        if (idClientParam != null && !idClientParam.isEmpty()) {
            Long idClient = Long.parseLong(idClientParam);
            listCommande = commandeDao.findByClientId(idClient);
            request.setAttribute("id_client_filter", idClient);
        } else {
            listCommande = commandeDao.findAll();
        }

        request.setAttribute("listCommande", listCommande);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/commande.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String idClientParam = request.getParameter("id_client");
        if (idClientParam != null && !idClientParam.isEmpty()) {
            request.setAttribute("preselectedClientId", Long.parseLong(idClientParam));
        }

        List<Client> listClient = clientDao.findAll();
        request.setAttribute("listClient", listClient);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/commande-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        Commande existingCommande = commandeDao.findById(id);
        List<Client> listClient = clientDao.findAll();
        request.setAttribute("commande", existingCommande);
        request.setAttribute("listClient", listClient);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/commande-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Date dateCommande = Date.valueOf(request.getParameter("dateCommande"));
        Long idClient = Long.parseLong(request.getParameter("client"));

        Commande newCommande = new Commande(0L, dateCommande, idClient);
        commandeDao.create(newCommande);
        response.sendRedirect("commandes?action=list");
    }

    private void updateCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        Date dateCommande = Date.valueOf(request.getParameter("dateCommande"));
        Long idClient = Long.parseLong(request.getParameter("client"));

        Commande commande = new Commande(id, dateCommande, idClient);
        commandeDao.update(commande);
        response.sendRedirect("commandes?action=list");
    }

    private void deleteCommande(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        commandeDao.delete(id);
        response.sendRedirect("commandes?action=list");
    }
}
