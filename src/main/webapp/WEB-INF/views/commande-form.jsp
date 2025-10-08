<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="row justify-content-center">
    <div class="col-md-8">
        <div class="card">
            <div class="card-header">
                <h2 class="page-title">
                    <c:if test="${commande != null}">Modifier la Commande</c:if>
                    <c:if test="${commande == null}">Ajouter une Commande</c:if>
                </h2>
            </div>
            <div class="card-body">
                <form action="commandes" method="post">
                    <c:if test="${commande != null}">
                        <input type="hidden" name="action" value="update"/>
                        <input type="hidden" name="id" value="<c:out value='${commande.idCommande}' />"/>
                    </c:if>
                    <c:if test="${commande == null}">
                        <input type="hidden" name="action" value="insert"/>
                    </c:if>

                    <fieldset class="form-group mb-3">
                        <label>Date de la Commande</label>
                        <input type="date" value="<c:out value='${commande.dateCommande}' />" class="form-control" name="dateCommande" required="required">
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Client</label>
                        <select name="client" class="form-control" <c:if test="${not empty preselectedClientId}">disabled</c:if>>
                            <c:forEach var="client" items="${listClient}">
                                <option value="<c:out value='${client.idClient}'/>"
                                    <c:choose>
                                        <c:when test="${not empty preselectedClientId && preselectedClientId == client.idClient}">selected</c:when>
                                        <c:when test="${commande != null && commande.idClient == client.idClient}">selected</c:when>
                                    </c:choose>
                                >
                                    <c:out value='${client.nom}'/>
                                </option>
                            </c:forEach>
                        </select>
                        <c:if test="${not empty preselectedClientId}">
                           <input type="hidden" name="client" value="${preselectedClientId}" />
                        </c:if>
                    </fieldset>

                    <button type="submit" class="btn btn-primary">Enregistrer</button>
                    <a href="commandes?action=list" class="btn btn-secondary">Annuler</a>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
