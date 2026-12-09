
package fr.urn.mastersime.imagebank.controller;

import java.io.File;
import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.urn.mastersime.imagebank.command.Command;
import fr.urn.mastersime.imagebank.command.SelectedCommand;
import fr.urn.mastersime.imagebank.model.Image;
import fr.urn.mastersime.imagebank.model.ImageBank;
import fr.urn.mastersime.imagebank.model.ImageCategory;

@WebServlet({ "", "/gallery" })
public class FrontController extends HttpServlet {

    @Inject
    @SelectedCommand
    private Command command;

    @Inject
    private ImageBank imageBank;

    @Override
    public void init() throws ServletException {
        super.init();

        String imagesPath = getServletContext().getRealPath("/images");

        if (imagesPath == null) {
            throw new ServletException("Impossible de trouver le dossier images.");
        }

        File imagesDirectory = new File(imagesPath);

        if (!imagesDirectory.isDirectory()) {
            throw new ServletException("Le dossier images est introuvable.");
        }

        File[] categoryDirectories = imagesDirectory.listFiles(File::isDirectory);

        if (categoryDirectories == null) {
            throw new ServletException("Impossible de lire les catégories.");
        }

        for (File categoryDirectory : categoryDirectories) {

            ImageCategory category = new ImageCategory(categoryDirectory.getName());

            File[] imageFiles = categoryDirectory.listFiles(File::isFile);

            if (imageFiles != null) {
                for (File imageFile : imageFiles) {

                    String imageUrl = "/images/"
                            + categoryDirectory.getName()
                            + "/"
                            + imageFile.getName();

                    category.addImage(
                            new Image(imageFile.getName(), imageUrl));
                }
            }

            imageBank.addCategory(category);
        }
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String view = command.process(request);

        request.getRequestDispatcher(view).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
