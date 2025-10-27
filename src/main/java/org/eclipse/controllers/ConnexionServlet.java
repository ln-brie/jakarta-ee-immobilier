package org.eclipse.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.models.Utilisateur;
import org.eclipse.repositories.UtilisateurDao;

@WebServlet({"/", "/deconnexion"})
public class ConnexionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UtilisateurDao utilisateurDao;
	
	@Override
	public void init() throws ServletException {
		utilisateurDao = new UtilisateurDao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (request.getServletPath().contains("deconnexion")) {
			var session = request.getSession();
			session.invalidate();
		}
		// affichage du formulaire de connexion
		request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String email = request.getParameter("email");
			String psw = request.getParameter("psw");
			Utilisateur currentUtilisateur = utilisateurDao.findByEmailAndPassword(email, psw);
			if (currentUtilisateur != null) { // l'utilisateur existe
				var session = request.getSession();
				session.setAttribute("utilisateur", currentUtilisateur);
				response.sendRedirect(request.getContextPath() + "/accueil");
				return;
			} else { // l'utilisateur n'existe pas
				request.setAttribute("erreur", "Vos identifiants sont incorrects.");
				request.setAttribute("email", email);
				request.setAttribute("psw", psw);
			}
		} catch (Exception e) { // erreur de traitement
			request.setAttribute("erreur", "Une erreur est survenue, veuillez réessayer");
		}
		doGet(request, response);

	}

}
