package fr.urn.mastersime.imagebank.command;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.inject.Inject;

import fr.urn.mastersime.imagebank.service.GalleryService;

public abstract class Command {

    @Inject
    protected GalleryService galleryService;

    public abstract String process(HttpServletRequest request);
}
