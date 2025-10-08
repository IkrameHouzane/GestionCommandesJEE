<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h1 class="page-title">Liste des Clients</h1>
    <a href="clients?action=new" class="btn btn-primary"><i class="bi bi-plus-lg"></i> Ajouter un client</a>
</div>

<div class="card">
    <div class="card-body">
        <table class="table table-hover">
            <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Email</th>
                    <th>Adresse</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="client" items="${listClient}">
                    <tr>
                        <td><c:out value="${client.idClient}" /></td>
                        <td><c:out value="${client.nom}" /></td>
                        <td><c:out value="${client.email}" /></td>
                        <td><c:out value="${client.adresse}" /></td>
                        <td>
                            <a href="commandes?action=list&id_client=<c:out value='${client.idClient}' />" class="btn btn-sm btn-info">Commandes</a>
                            <a href="clients?action=edit&id=<c:out value='${client.idClient}' />" class="btn btn-sm btn-warning">Modifier</a>
                            <a href="clients?action=delete&id=<c:out value='${client.idClient}' />" class="btn btn-sm btn-danger" onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce client ?')">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="footer.jsp" %>

