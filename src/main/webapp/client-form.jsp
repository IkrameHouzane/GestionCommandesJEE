<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="row justify-content-center">
    <div class="col-md-8">
        <div class="card">
            <div class="card-header">
                <h2 class="page-title">
                    <c:if test="${client != null}">Modifier le Client</c:if>
                    <c:if test="${client == null}">Ajouter un Client</c:if>
                </h2>
            </div>
            <div class="card-body">
                <form action="clients" method="post">
                    <c:if test="${client != null}">
                        <input type="hidden" name="action" value="update"/>
                        <input type="hidden" name="id" value="<c:out value='${client.idClient}' />"/>
                    </c:if>
                    <c:if test="${client == null}">
                        <input type="hidden" name="action" value="insert"/>
                    </c:if>

                    <fieldset class="form-group mb-3">
                        <label>Nom du Client</label>
                        <input type="text" value="<c:out value='${client.nom}' />" class="form-control" name="nom" required="required">
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Email</label>
                        <input type="email" value="<c:out value='${client.email}' />" class="form-control" name="email">
                    </fieldset>

                    <fieldset class="form-group mb-3">
                        <label>Adresse</label>
                        <input type="text" value="<c:out value='${client.adresse}' />" class="form-control" name="adresse">
                    </fieldset>

                    <button type="submit" class="btn btn-primary">Enregistrer</button>
                    <a href="clients?action=list" class="btn btn-secondary">Annuler</a>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
