package fr.urn.mastersime.imagebank.command;

import jakarta.enterprise.context.Dependent;
import jakarta.servlet.http.HttpServletRequest;

@Dependent
public class RandomGalleryCommand extends Command {

    @Override
    public String process(HttpServletRequest request) {

        request.setAttribute("images", galleryService.getRandomImages(50));

        return "/WEB-INF/views/gallery.jsp";
    }
}
