package fr.urn.mastersime.imagebank.command;

import jakarta.enterprise.context.Dependent;
import jakarta.servlet.http.HttpServletRequest;

@Dependent
public class CustomGalleryCommand extends Command {

    @Override
    public String process(HttpServletRequest request) {

        String category = request.getParameter("category");
        String numberParameter = request.getParameter("number");

        // Afficher le formulaire
        if ("select".equals(request.getParameter("page"))
                || category == null
                || numberParameter == null) {

            request.setAttribute(
                    "categories",
                    galleryService.getCategories());

            return "/WEB-INF/views/custom.jsp";
        }

        // Traiter le formulaire envoyé
        try {
            int number = Integer.parseInt(numberParameter);

            if (category.isBlank() || number <= 0) {
                request.setAttribute("error", "Les paramètres sont invalides.");
                return "/WEB-INF/views/error.jsp";
            }

            request.setAttribute(
                    "images",
                    galleryService.getRandomImages(category, number));

            return "/WEB-INF/views/gallery.jsp";

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Le nombre d'images est invalide.");
            return "/WEB-INF/views/error.jsp";
        }
    }
}
