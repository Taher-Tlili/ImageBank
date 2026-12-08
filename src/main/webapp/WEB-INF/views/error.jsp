<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur - ImageBank</title>
</head>
<body>

    <h1>Une erreur est survenue</h1>

    <!-- Affichage du message transmis par la commande -->
    <p>${requestScope.error}</p>

    <p>
        <a href="${pageContext.request.contextPath}/?page=select">
            Réessayer
        </a>
    </p>

    <p>
        <a href="${pageContext.request.contextPath}/">
            Retour à l'accueil
        </a>
    </p>

</body>
</html>
