package org.eclipse.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.config.MySqlConnection;
import org.eclipse.models.Annonce;
import org.eclipse.models.Favori;
import org.eclipse.models.Utilisateur;

public class FavoriDao implements GenericDao<Favori, Integer> {
	
	private UtilisateurDao utilisateurDao = new UtilisateurDao();
	private AnnonceDao annonceDao = new AnnonceDao();
	
	@Override
	public List<Favori> findAll() {
		List<Favori> favoris = null;
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				Statement statement = connection.createStatement();
				String select = "SELECT * FROM favori";
				ResultSet resultSet = statement.executeQuery(select);
				favoris = new ArrayList<Favori>();
				while (resultSet.next()) {
					int id = resultSet.getInt("id");
					Utilisateur utilisateur = utilisateurDao.findById(resultSet.getInt("idUtilisateur"));
					Annonce annonce = annonceDao.findById(resultSet.getInt("idAnnonce"));
				favoris.add(new Favori(id, utilisateur, annonce));
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération des favoris");
			}
		}
		return favoris;
	}

	@Override
	public Favori findById(Integer id) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM favori WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setInt(1, id);
				ResultSet resultSet = statement.executeQuery();
				if (resultSet.next()) {
					Utilisateur utilisateur = utilisateurDao.findById(resultSet.getInt("idUtilisateur"));
					Annonce annonce = annonceDao.findById(resultSet.getInt("idAnnonce"));
					return new Favori(id, utilisateur, annonce);
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération du favori");
			}
		}
		return null;
	}

	@Override
	public Favori save(Favori model) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String insert = "INSERT INTO favori VALUES (null, ?, ?)";
				PreparedStatement statement = connection.prepareStatement(insert,
						PreparedStatement.RETURN_GENERATED_KEYS);
				statement.setInt(1, model.getUtilisateur().getId());
				statement.setInt(2, model.getAnnonce().getId());
				statement.executeUpdate();
				ResultSet result = statement.getGeneratedKeys();
				if (result.next()) {
					model.setId(result.getInt(1));
					return model;
				}
			} catch (Exception e) {
				System.err.println("Problème d'insertion du favori");
			}
		}
		return null;
	}

	@Override
	public Favori update(Favori model) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String update = "UPDATE favori SET idUtilisateur = ?, idAnnonce = ? WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(update);
				statement.setInt(1, model.getUtilisateur().getId());
				statement.setInt(2, model.getAnnonce().getId());
				statement.setInt(3, model.getId());
				int result = statement.executeUpdate();
				if (result > 0) {
					return model;
				}
			} catch (Exception e) {
				System.err.println("Problème d'insertion du favori");
			}
		}
		return null;
	}

	@Override
	public boolean remove(Integer id) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String delete = "DELETE FROM favori WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(delete);
				statement.setInt(1, id);
				int result = statement.executeUpdate();
				return result > 0;
			} catch (Exception e) {
				System.err.println("Problème de récupération du favori");
			}
		}
		return false;
	}
	
	public List<Favori> findByIdUtilisateur(int idUtilisateur) {
		List<Favori> favoris = null;
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM favori WHERE idUtilisateur = ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setInt(1, idUtilisateur);
				ResultSet resultSet = statement.executeQuery();
				favoris = new ArrayList<Favori>();
				while (resultSet.next()) {
					int id = resultSet.getInt("id");
					Utilisateur utilisateur = utilisateurDao.findById(idUtilisateur);
					Annonce annonce = annonceDao.findById(resultSet.getInt("idAnnonce"));
				favoris.add(new Favori(id, utilisateur, annonce));
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération des favoris");
			}
		}
		return favoris;
	}


}
