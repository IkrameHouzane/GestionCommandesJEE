<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h1 class="page-title">Liste des Produits</h1>
    <a href="produits?action=new" class="btn btn-primary"><i class="bi bi-plus-lg"></i> Ajouter un produit</a>
</div>

<div class="card">
    <div class="card-body">
        <table class="table table-hover">
            <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prix</th>
                    <th>Stock</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="produit" items="${listProduit}">
                    <tr>
                        <td><c:out value="${produit.idProduit}" /></td>
                        <td><c:out value="${produit.nom}" /></td>
                        <td><c:out value="${produit.prix}" /> &euro;</td>
                        <td><c:out value="${produit.stock}" /></td>
                        <td>
                            <a href="produits?action=edit&id=<c:out value='${produit.idProduit}' />" class="btn btn-sm btn-warning">Modifier</a>
                            <a href="produits?action=delete&id=<c:out value='${produit.idProduit}' />" class="btn btn-sm btn-danger" onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce produit ?')">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="footer.jsp" %>
