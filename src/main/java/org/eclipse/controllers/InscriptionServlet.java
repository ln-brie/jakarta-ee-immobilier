package org.eclipse.controllers;

import java.io.IOException;

import org.eclipse.models.Utilisateur;
import org.eclipse.repositories.UtilisateurDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/inscription")
public class InscriptionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UtilisateurDao utilisateurDao;

	@Override
	public void init() throws ServletException {
		utilisateurDao = new UtilisateurDao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String nom = request.getParameter("nom");
			String prenom = request.getParameter("prenom");
			String email = request.getParameter("email");
			String psw = request.getParameter("psw");
			
			if (utilisateurDao.save(new Utilisateur(nom, prenom, email, psw)) != null) {
				response.sendRedirect(request.getContextPath() + "/");
				return;
			} else { // l'utilisateur n'existe pas
				request.setAttribute("erreur", "Inscription impossible, veuillez vérifier vos informations");
				request.setAttribute("nom", nom);
				request.setAttribute("prenom", prenom);
				request.setAttribute("email", email);
				request.setAttribute("psw", psw);
			}
		} catch (Exception e) { // erreur de traitement
			request.setAttribute("erreur", "Une erreur est survenue, veuillez réessayer");
		}
		doGet(request, response);
	}

}
