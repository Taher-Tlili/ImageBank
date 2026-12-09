<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Galerie d'images - ImageBank</title>
    <style>
        .gallery {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
        }

        .gallery img {
            height: 150px;
        }
    </style>
</head>
<body>

    <p>
        <a href="${pageContext.request.contextPath}/">Aléatoire</a>
        |
        <a href="${pageContext.request.contextPath}/?page=select">Personnalisé</a>
    </p>

    <h1>Galerie d'images</h1>

    <!-- Affichage des images récupérées par la commande -->
    <div class="gallery">
        <c:forEach var="image" items="${requestScope.images}">
            <a href="${pageContext.request.contextPath}${image.url}">
                <img src="${pageContext.request.contextPath}${image.url}"
                     alt="${image.name}">
            </a>
        </c:forEach>
    </div>

</body>
</html>
