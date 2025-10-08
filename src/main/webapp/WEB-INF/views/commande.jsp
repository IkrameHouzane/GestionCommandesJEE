<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h1 class="page-title">Liste des Commandes</h1>
    <a href="commandes?action=new<c:if test='${not empty id_client_filter}'>&id_client=${id_client_filter}</c:if>" class="btn btn-primary"><i class="bi bi-plus-lg"></i> Ajouter une commande</a>
</div>

<div class="card">
    <div class="card-body">
        <table class="table table-hover">
            <thead class="table-light">
                <tr>
                    <th>ID Commande</th>
                    <th>Date</th>
                    <th>ID Client</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="commande" items="${listCommande}">
                    <tr>
                        <td><c:out value="${commande.idCommande}" /></td>
                        <td><c:out value="${commande.dateCommande}" /></td>
                        <td><c:out value="${commande.idClient}" /></td>
                        <td>
                            <a href="commandes?action=edit&id=<c:out value='${commande.idCommande}' />" class="btn btn-sm btn-warning">Modifier</a>
                            <a href="commandes?action=delete&id=<c:out value='${commande.idCommande}' />" class="btn btn-sm btn-danger" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette commande ?')">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="footer.jsp" %>
