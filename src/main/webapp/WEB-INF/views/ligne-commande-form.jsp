<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="row justify-content-center">
    <div class="col-md-8">
        <div class="card">
            <div class="card-header">
                <h2 class="page-title">
                    <c:if test="${ligneCommande != null}">Modifier la Ligne de Commande</c:if>
                    <c:if test="${ligneCommande == null}">Ajouter une Ligne de Commande</c:if>
                </h2>
            </div>
            <div class="card-body">
                <form action="lignes_commande" method="post">
                    <c:if test="${not empty errorMessage}">
                        <div class="alert alert-danger" role="alert">
                            <c:out value="${errorMessage}"/>
                        </div>
                    </c:if>

                    <c:if test="${ligneCommande != null}">
                        <input type="hidden" name="action" value="update"/>
                        <input type="hidden" name="id" value="<c:out value='${ligneCommande.idLigne}' />"/>
                    </c:if>
                    <c:if test="${ligneCommande == null}">
                        <input type="hidden" name="action" value="insert"/>
                    </c:if>

                    <fieldset class="form-group mb-3">
                        <label>Commande ID</label>
                        <select name="commande" class="form-control">
                            <c:forEach var="commande" items="${listCommande}">
                                <option value="<c:out value='${commande.idCommande}'/>"
                                    <c:if test="${ligneCommande != null && ligneCommande.idCommande == commande.idCommande}">selected</c:if>
                                >
                                    Commande N° <c:out value='${commande.idCommande}'/>
                                </option>
                            </c:forEach>
                        </select>
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Produit</label>
                        <select name="produit" class="form-control">
                            <c:forEach var="produit" items="${listProduit}">
                                <option value="<c:out value='${produit.idProduit}'/>"
                                    <c:if test="${ligneCommande != null && ligneCommande.idProduit == produit.idProduit}">selected</c:if>
                                >
                                    <c:out value='${produit.nom}'/>
                                </option>
                            </c:forEach>
                        </select>
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Quantité</label>
                        <input type="number" value="<c:out value='${ligneCommande.quantite}' />" class="form-control" name="quantite">
                    </fieldset>

                    <button type="submit" class="btn btn-primary">Enregistrer</button>
                    <a href="lignes_commande?action=list" class="btn btn-secondary">Annuler</a>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
