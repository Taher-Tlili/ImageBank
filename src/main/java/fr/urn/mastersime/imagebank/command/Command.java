package fr.urn.mastersime.imagebank.command;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.inject.Inject;

public abstract class Command {

    public abstract String process(HttpServletRequest request);
}
