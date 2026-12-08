<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Galerie d'images - ImageBank</title>
</head>
<body>

    <h1>Galerie d'images</h1>

    <p>
        <a href="${pageContext.request.contextPath}/?page=select">
            Créer une galerie personnalisée
        </a>
    </p>

    <!-- Affichage des images récupérées par la commande -->
    <div>
        <c:forEach var="image" items="${requestScope.images}">
            <div>
                <img
                    src="${pageContext.request.contextPath}${image.path}"
                    alt="${image.name}"
                    style="max-width: 250px; margin: 10px;">
                <p>${image.name}</p>
            </div>
        </c:forEach>
    </div>

</body>
</html>
