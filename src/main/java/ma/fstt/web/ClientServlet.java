package ma.fstt.web;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.entities.Client;
import ma.fstt.service.IClientDao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "ClientServlet", urlPatterns = {"/clients"})
public class ClientServlet extends HttpServlet {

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
                    deleteClient(request, response);
                    break;
                default:
                    listClients(request, response);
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
                    insertClient(request, response);
                    break;
                case "update":
                    updateClient(request, response);
                    break;
                default:
                    listClients(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listClients(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<Client> listClient = clientDao.findAll();
        request.setAttribute("listClient", listClient);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/client.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/client-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        Client existingClient = clientDao.findById(id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/client-form.jsp");
        request.setAttribute("client", existingClient);
        dispatcher.forward(request, response);
    }

    private void insertClient(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String adresse = request.getParameter("adresse");

        Client newClient = new Client(0L, nom, email, adresse);
        clientDao.create(newClient);
        response.sendRedirect("clients?action=list");
    }

    private void updateClient(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String adresse = request.getParameter("adresse");

        Client client = new Client(id, nom, email, adresse);
        clientDao.update(client);
        response.sendRedirect("clients?action=list");
    }

    private void deleteClient(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id = Long.parseLong(request.getParameter("id"));
        clientDao.delete(id);
        response.sendRedirect("clients?action=list");
    }
}
