package fr.urn.mastersime.imagebank.command;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.servlet.http.HttpServletRequest;

import fr.urn.mastersime.imagebank.command.Command;
import fr.urn.mastersime.imagebank.command.RandomGalleryCommand;
import fr.urn.mastersime.imagebank.command.CustomGalleryCommand;

@RequestScoped
public class CommandProducer {

    @Produces
    @SelectedCommand
    public Command produceCommand(HttpServletRequest request, RandomGalleryCommand randomCommand,
            CustomGalleryCommand customCommand) {

        if ("select".equals(request.getParameter("page"))
                || request.getParameter("category") != null
                || request.getParameter("number") != null) {

            return customCommand;
        }

        return randomCommand;
    }
}
