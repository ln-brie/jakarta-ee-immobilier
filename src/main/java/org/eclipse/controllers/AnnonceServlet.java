package org.eclipse.controllers;

import java.io.IOException;
import java.util.List;

import org.eclipse.models.Annonce;
import org.eclipse.models.Utilisateur;
import org.eclipse.repositories.AnnonceDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet({"/mes-annonces", "/mes-annonces/modifier", "/mes-annonces/supprimer", "/mes-annonces/ajouter"})
public class AnnonceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AnnonceDao annonceDao;
	
	@Override
		public void init() throws ServletException {
			annonceDao = new AnnonceDao();
		}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (request.getServletPath().contains("modifier")) {
			int idAnnonce = Integer.parseInt(request.getParameter("idAnnonce"));
			Annonce annonceToUpdate = annonceDao.findById(idAnnonce);
			request.setAttribute("annonce", annonceToUpdate);
			request.getRequestDispatcher("/WEB-INF/edit-annonce.jsp").forward(request, response);
		} else {	
			if (request.getServletPath().contains("supprimer")) {
				int idAnnonce = Integer.parseInt(request.getParameter("idAnnonce"));
				annonceDao.remove(idAnnonce);
			}
			Utilisateur currentUtilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");
			List<Annonce> annonces = annonceDao.findByUtilisateurId(currentUtilisateur.getId());
			request.setAttribute("annonces", annonces);
			request.getRequestDispatcher("/WEB-INF/mes-annonces.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (request.getServletPath().contains("ajouter")) {
			Utilisateur currentUtilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");
			try {
				String titre = request.getParameter("titre");
				String description = request.getParameter("description");
				double prix = Double.parseDouble(request.getParameter("prix"));
				String ville = request.getParameter("ville");
				
				Annonce annonce = new Annonce(titre, description, prix, ville, currentUtilisateur);
				if (annonceDao.save(annonce) != null) {
					response.sendRedirect(request.getContextPath() + "/mes-annonces");
					return;
				} else {
					request.setAttribute("titre", titre);
					request.setAttribute("description", description);
					request.setAttribute("ville", ville);
					request.setAttribute("prix", prix);
					request.setAttribute("erreur", "Veuillez vérifier vos informations." );
					request.getRequestDispatcher("/WEB-INF/mes-annonces.jsp").forward(request, response);
					return;
				}
				
			} catch (Exception e) {
				request.setAttribute("erreur", "L'annonce n'a pas pu être enregistrée." );
			}
			request.getRequestDispatcher("/WEB-INF/mes-annonces.jsp").forward(request, response);
			return;
		}

		
		if (request.getServletPath().contains("modifier")) {
			try {
				Utilisateur currentUtilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");
				System.out.println(currentUtilisateur);
				int id = Integer.parseInt(request.getParameter("id"));
				String titre = request.getParameter("titre");
				String description = request.getParameter("description");
				double prix = Double.parseDouble(request.getParameter("prix"));
				String ville = request.getParameter("ville");
				
				Annonce annonce = new Annonce(id, titre, description, prix, ville, currentUtilisateur);
				System.out.println(annonce);
				if (annonceDao.update(annonce) != null) {
					response.sendRedirect(request.getContextPath() + "/mes-annonces");
					return;
				} else {
					request.setAttribute("titre", titre);
					request.setAttribute("description", description);
					request.setAttribute("ville", ville);
					request.setAttribute("prix", prix);
					request.setAttribute("erreur", "Veuillez vérifier vos informations." );
					request.getRequestDispatcher("/WEB-INF/edit-annonce.jsp").forward(request, response);
				}
				
			} catch (Exception e) {
				request.setAttribute("erreur", "Les modifications n'ont pas pu être enregistrées." );
			}
			request.getRequestDispatcher("/WEB-INF/mes-annonces.jsp").forward(request, response);
			return;
		}
	}

}
