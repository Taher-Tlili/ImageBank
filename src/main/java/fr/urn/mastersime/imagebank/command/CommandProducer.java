package fr.urn.mastersime.imagebank.command;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.servlet.http.HttpServletRequest;

@RequestScoped
public class CommandProducer {

    // @RequestScoped sur la méthode : la commande est choisie à chaque requête
    @Produces
    @RequestScoped
    @SelectedCommand
    public Command produceCommand(
            HttpServletRequest request,
            RandomGalleryCommand randomCommand,
            CustomGalleryCommand customCommand) {

        if ("select".equals(request.getParameter("page"))
                || request.getParameter("category") != null
                || request.getParameter("number") != null) {

            return customCommand;
        }

        return randomCommand;
    }
}
