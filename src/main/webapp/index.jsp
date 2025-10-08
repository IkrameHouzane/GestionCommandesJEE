<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/header.jsp" %>

<div class="px-4 py-5 my-5 text-center">
    <h1 class="display-5 fw-bold page-title">Système de Gestion des Commandes</h1>
    <div class="col-lg-6 mx-auto">
        <p class="lead mb-4">Bienvenue sur le tableau de bord. Choisissez une section à administrer.</p>
    </div>
</div>

<div class="row text-center">
    <div class="col-md-3 mb-4">
        <div class="card card-dashboard h-100">
            <a href="clients" class="text-decoration-none text-dark">
                <div class="card-body">
                    <i class="bi bi-people"></i>
                    <h5 class="card-title mt-3">Clients</h5>
                    <p class="card-text">Gérer la base de données des clients.</p>
                </div>
            </a>
        </div>
    </div>
    <div class="col-md-3 mb-4">
        <div class="card card-dashboard h-100">
            <a href="produits" class="text-decoration-none text-dark">
                <div class="card-body">
                    <i class="bi bi-box"></i>
                    <h5 class="card-title mt-3">Produits</h5>
                    <p class="card-text">Gérer le catalogue et le stock des produits.</p>
                </div>
            </a>
        </div>
    </div>
    <div class="col-md-3 mb-4">
        <div class="card card-dashboard h-100">
            <a href="commandes" class="text-decoration-none text-dark">
                <div class="card-body">
                    <i class="bi bi-receipt"></i>
                    <h5 class="card-title mt-3">Commandes</h5>
                    <p class="card-text">Suivre et administrer les commandes.</p>
                </div>
            </a>
        </div>
    </div>
    <div class="col-md-3 mb-4">
        <div class="card card-dashboard h-100">
            <a href="lignes_commande" class="text-decoration-none text-dark">
                <div class="card-body">
                    <i class="bi bi-list-ol"></i>
                    <h5 class="card-title mt-3">Lignes de Commande</h5>
                    <p class="card-text">Voir le détail de toutes les commandes.</p>
                </div>
            </a>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/views/footer.jsp" %>

