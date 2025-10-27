package org.eclipse.controllers;

import java.io.IOException;
import java.util.List;

import org.eclipse.models.Annonce;
import org.eclipse.models.Favori;
import org.eclipse.models.Utilisateur;
import org.eclipse.repositories.AnnonceDao;
import org.eclipse.repositories.FavoriDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AnnonceDao annonceDao;
	private FavoriDao favoriDao;

	@Override
	public void init() throws ServletException {
		annonceDao = new AnnonceDao();
		favoriDao = new FavoriDao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		var currentUtilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");
		List<Annonce> annonces = annonceDao.findNotByUtilisateurId(currentUtilisateur.getId());
		request.setAttribute("annonces", annonces);
		
		List<Favori> favoris = favoriDao.findByIdUtilisateur(currentUtilisateur.getId());
		request.setAttribute("favoris", favoris);

		request.getRequestDispatcher("/WEB-INF/accueil.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
