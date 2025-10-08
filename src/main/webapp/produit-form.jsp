<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="row justify-content-center">
    <div class="col-md-8">
        <div class="card">
            <div class="card-header">
                <h2 class="page-title">
                    <c:if test="${produit != null}">Modifier le Produit</c:if>
                    <c:if test="${produit == null}">Ajouter un Produit</c:if>
                </h2>
            </div>
            <div class="card-body">
                <form action="produits" method="post">
                    <c:if test="${produit != null}">
                        <input type="hidden" name="action" value="update"/>
                        <input type="hidden" name="id" value="<c:out value='${produit.idProduit}' />"/>
                    </c:if>
                    <c:if test="${produit == null}">
                        <input type="hidden" name="action" value="insert"/>
                    </c:if>

                    <fieldset class="form-group mb-3">
                        <label>Nom du Produit</label>
                        <input type="text" value="<c:out value='${produit.nom}' />" class="form-control" name="nom" required="required">
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Prix</label>
                        <input type="number" step="0.01" value="<c:out value='${produit.prix}' />" class="form-control" name="prix">
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Stock</label>
                        <input type="number" value="<c:out value='${produit.stock}' />" class="form-control" name="stock">
                    </fieldset>

                    <button type="submit" class="btn btn-primary">Enregistrer</button>
                    <a href="produits?action=list" class="btn btn-secondary">Annuler</a>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
