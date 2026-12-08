<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Galerie personnalisée - ImageBank</title>
</head>
<body>

    <h1>Créer une galerie personnalisée</h1>

    <!-- Le formulaire renvoie les paramètres au FrontController -->
    <form method="get"
          action="${pageContext.request.contextPath}/">

        <label for="category">Choisir une catégorie :</label>

        <select name="category" id="category" required>
            <c:forEach var="category" items="${requestScope.categories}">
                <option value="${category.name}">
                    ${category.name}
                </option>
            </c:forEach>
        </select>

        <br><br>

        <label for="number">Nombre d'images :</label>
        <input type="number"
               id="number"
               name="number"
               min="1"
               required>

        <br><br>

        <button type="submit">Afficher la galerie</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/">
            Retour à la galerie
        </a>
    </p>

</body>
</html>
