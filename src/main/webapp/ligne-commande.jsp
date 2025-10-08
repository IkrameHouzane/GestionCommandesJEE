<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h1 class="page-title">Liste des Lignes de Commande</h1>
    <a href="lignes_commande?action=new" class="btn btn-primary"><i class="bi bi-plus-lg"></i> Ajouter une ligne</a>
</div>

<div class="card">
    <div class="card-body">
        <table class="table table-hover">
            <thead class="table-light">
                <tr>
                    <th>ID Ligne</th>
                    <th>ID Commande</th>
                    <th>ID Produit</th>
                    <th>Quantité</th>
                    <th>Prix Total</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="ligne" items="${listLigneCommande}">
                    <tr>
                        <td><c:out value="${ligne.idLigne}" /></td>
                        <td><c:out value="${ligne.idCommande}" /></td>
                        <td><c:out value="${ligne.idProduit}" /></td>
                        <td><c:out value="${ligne.quantite}" /></td>
                        <td><c:out value="${ligne.prixTotal}" /> &euro;</td>
                        <td>
                            <a href="lignes_commande?action=edit&id=<c:out value='${ligne.idLigne}' />" class="btn btn-sm btn-warning">Modifier</a>
                            <a href="lignes_commande?action=delete&id=<c:out value='${ligne.idLigne}' />" class="btn btn-sm btn-danger" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette ligne ?')">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="footer.jsp" %>
