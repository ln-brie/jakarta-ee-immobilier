package org.eclipse.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.config.MySqlConnection;
import org.eclipse.models.Annonce;
import org.eclipse.models.Utilisateur;

public class AnnonceDao implements GenericDao<Annonce, Integer> {

	private UtilisateurDao utilisateurDao = new UtilisateurDao();

	@Override
	public List<Annonce> findAll() {
		List<Annonce> annonces = null;
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				Statement statement = connection.createStatement();
				String select = "SELECT * FROM annonce";
				ResultSet resultSet = statement.executeQuery(select);
				annonces = new ArrayList<Annonce>();
				while (resultSet.next()) {
					int id = resultSet.getInt("id");
					String titre = resultSet.getString("titre");
					String description = resultSet.getString("description");
					double prix = resultSet.getDouble("prix");
					String ville = resultSet.getString("ville");
					Utilisateur utilisateur = utilisateurDao.findById(resultSet.getInt("idUtilisateur"));
					annonces.add(new Annonce(id, titre, description, prix, ville, utilisateur));
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération des annonces");
			}
		}
		return annonces;
	}

	@Override
	public Annonce findById(Integer id) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM annonce WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setInt(1, id);
				ResultSet resultSet = statement.executeQuery();
				if (resultSet.next()) {
					String titre = resultSet.getString("titre");
					String description = resultSet.getString("description");
					double prix = resultSet.getDouble("prix");
					String ville = resultSet.getString("ville");
					Utilisateur utilisateur = utilisateurDao.findById(resultSet.getInt("idUtilisateur"));
					return new Annonce(id, titre, description, prix, ville, utilisateur);
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération de l'annonce");
			}
		}
		return null;
	}

	@Override
	public Annonce save(Annonce model) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String insert = "INSERT INTO annonce VALUES (null, ?, ?, ?, ?, ?)";
				PreparedStatement statement = connection.prepareStatement(insert,
						PreparedStatement.RETURN_GENERATED_KEYS);
				statement.setString(1, model.getTitre());
				statement.setString(2, model.getDescription());
				statement.setDouble(3, model.getPrix());
				statement.setString(4, model.getVille());
				statement.setInt(5, model.getUtilisateur().getId());
				statement.executeUpdate();
				ResultSet result = statement.getGeneratedKeys();
				if (result.next()) {
					model.setId(result.getInt(1));
					return model;
				}
			} catch (Exception e) {
				System.err.println("Problème d'insertion de l'annonce");
			}
		}
		return null;
	}

	@Override
	public Annonce update(Annonce model) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String update = "UPDATE annonce SET titre = ?, description = ?, prix= ?, ville = ?, idUtilisateur=? WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(update);
				statement.setString(1, model.getTitre());
				statement.setString(2, model.getDescription());
				statement.setDouble(3, model.getPrix());
				statement.setString(4, model.getVille());
				statement.setInt(5, model.getUtilisateur().getId());
				statement.setInt(6, model.getId());
				int result = statement.executeUpdate();
				if (result > 0) {
					return model;
				}
			} catch (Exception e) {
				System.err.println("Problème d'insertion de l'annonce");
			}
		}
		return null;
	}

	@Override
	public boolean remove(Integer id) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String delete = "DELETE FROM annonce WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(delete);
				statement.setInt(1, id);
				int result = statement.executeUpdate();
				return result > 0;
			} catch (Exception e) {
				System.err.println("Problème de récupération de l'annonce");
			}
		}
		return false;
	}

	public List<Annonce> findByUtilisateurId(int id) {
		List<Annonce> annonces = null;
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM annonce  WHERE idUtilisateur = ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setInt(1, id);
				ResultSet resultSet = statement.executeQuery();
				annonces = new ArrayList<Annonce>();
				while (resultSet.next()) {
					int idAnnonce = resultSet.getInt("id");
					String titre = resultSet.getString("titre");
					String description = resultSet.getString("description");
					double prix = resultSet.getDouble("prix");
					String ville = resultSet.getString("ville");
					Utilisateur utilisateur = utilisateurDao.findById(id);
					annonces.add(new Annonce(idAnnonce, titre, description, prix, ville, utilisateur));
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération des annonces");
			}
		}
		return annonces;
	}

	public List<Annonce> findNotByUtilisateurId(int id) {
		List<Annonce> annonces = null;
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM annonce WHERE idUtilisateur != ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setInt(1, id);
				ResultSet resultSet = statement.executeQuery();
				annonces = new ArrayList<Annonce>();
				while (resultSet.next()) {
					int idAnnonce = resultSet.getInt("id");
					String titre = resultSet.getString("titre");
					String description = resultSet.getString("description");
					double prix = resultSet.getDouble("prix");
					String ville = resultSet.getString("ville");
					Utilisateur utilisateur = utilisateurDao.findById(id);
					annonces.add(new Annonce(idAnnonce, titre, description, prix, ville, utilisateur));
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération des annonces");
			}
		}
		return annonces;
	}

}
