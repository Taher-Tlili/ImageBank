package fr.urn.mastersime.imagebank.controller;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.urn.mastersime.imagebank.command.Command;
import fr.urn.mastersime.imagebank.command.SelectedCommand;

@WebServlet("/")
public class FrontController extends HttpServlet {

    @Inject
    @SelectedCommand
    private Command command;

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
