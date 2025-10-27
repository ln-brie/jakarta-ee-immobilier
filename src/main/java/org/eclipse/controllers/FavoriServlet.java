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

@WebServlet({ "/mes-favoris", "/add-favori", "/remove-favori" })
public class FavoriServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FavoriDao favoriDao;
	private AnnonceDao annonceDao;
	
	@Override
	public void init() throws ServletException {
		favoriDao = new FavoriDao();
		annonceDao = new AnnonceDao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Utilisateur currentUtilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");
		
		if (request.getServletPath().contains("mes-favoris")) {			
			List<Favori> favoris =  favoriDao.findByIdUtilisateur(currentUtilisateur.getId());
			request.setAttribute("favoris", favoris);
			request.getRequestDispatcher("/WEB-INF/mes-favoris.jsp").forward(request, response);
		} else if (request.getServletPath().contains("add-favori")) {
			int idAnnonce = Integer.parseInt(request.getParameter("idAnnonce"));
			Annonce annonce = annonceDao.findById(idAnnonce);
			favoriDao.save(new Favori(currentUtilisateur, annonce));
			response.sendRedirect(request.getContextPath() + "/accueil");	
			return;
		} else if (request.getServletPath().contains("remove-favori")) {
			int idFavori = Integer.parseInt(request.getParameter("idFavori"));
			favoriDao.remove(idFavori);
			response.sendRedirect(request.getHeader("referer"));	
			return;
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
