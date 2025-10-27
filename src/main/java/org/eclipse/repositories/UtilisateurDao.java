package org.eclipse.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.config.MySqlConnection;
import org.eclipse.models.Utilisateur;

public class UtilisateurDao implements GenericDao<Utilisateur, Integer> {
	@Override
	public List<Utilisateur> findAll() {
		List<Utilisateur> utilisateurs = null;
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				Statement statement = connection.createStatement();
				String select = "SELECT * FROM utilisateur";
				ResultSet resultSet = statement.executeQuery(select);
				utilisateurs = new ArrayList<Utilisateur>();
				while (resultSet.next()) {
					int id = resultSet.getInt("id");
					String nom = resultSet.getString("nom");
					String prenom = resultSet.getString("prenom");
					String email = resultSet.getString("email");
					String mdp = resultSet.getString("motDePasse");
				utilisateurs.add(new Utilisateur(id, nom, prenom, email, mdp));
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération des utilisateurs");
			}
		}
		return utilisateurs;
	}

	@Override
	public Utilisateur findById(Integer id) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM utilisateur WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setInt(1, id);
				ResultSet resultSet = statement.executeQuery();
				if (resultSet.next()) {
					String nom = resultSet.getString("nom");
					String prenom = resultSet.getString("prenom");
					String email = resultSet.getString("email");
					String mdp = resultSet.getString("motDePasse");
					return new Utilisateur(id, nom, prenom, email, mdp);
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération de l'utilisateur");
			}
		}
		return null;
	}

	@Override
	public Utilisateur save(Utilisateur model) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String insert = "INSERT INTO utilisateur VALUES (null, ?, ?, ?, ?)";
				PreparedStatement statement = connection.prepareStatement(insert,
						PreparedStatement.RETURN_GENERATED_KEYS);
				statement.setString(1, model.getNom());
				statement.setString(2, model.getPrenom());
				statement.setString(3, model.getEmail());
				statement.setString(4, model.getMotDePasse());
				statement.executeUpdate();
				ResultSet result = statement.getGeneratedKeys();
				if (result.next()) {
					model.setId(result.getInt(1));
					return model;
				}
			} catch (Exception e) {
				System.err.println("Problème d'insertion de l'utilisateur");
			}
		}
		return null;
	}

	@Override
	public Utilisateur update(Utilisateur model) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String update = "UPDATE utilisateur SET nom = ?, prenom = ?, email= ?, motDePasse = ? WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(update);
				statement.setString(1, model.getNom());
				statement.setString(2, model.getPrenom());
				statement.setString(3, model.getEmail());
				statement.setString(4, model.getMotDePasse());
				statement.setInt(5, model.getId());
				int result = statement.executeUpdate();
				if (result > 0) {
					return model;
				}
			} catch (Exception e) {
				System.err.println("Problème d'insertion de l'utilisateur");
			}
		}
		return null;
	}

	@Override
	public boolean remove(Integer id) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String delete = "DELETE FROM utilisateur WHERE id = ?";
				PreparedStatement statement = connection.prepareStatement(delete);
				statement.setInt(1, id);
				int result = statement.executeUpdate();
				return result > 0;
			} catch (Exception e) {
				System.err.println("Problème de récupération de l'utilisateur");
			}
		}
		return false;
	}
	
	public Utilisateur findByEmailAndPassword(String email, String motDePasse) {
		Connection connection = MySqlConnection.getConnection();
		if (connection != null) {
			try {
				String select = "SELECT * FROM utilisateur WHERE email = ? AND motDePasse = ?";
				PreparedStatement statement = connection.prepareStatement(select);
				statement.setString(1, email);
				statement.setString(2, motDePasse);
				ResultSet resultSet = statement.executeQuery();
				if (resultSet.next()) {
					int id = resultSet.getInt("id");
					String nom = resultSet.getString("nom");
					String prenom = resultSet.getString("prenom");
					String mail = resultSet.getString("email");
					String mdp = resultSet.getString("motDePasse");
					return new Utilisateur(id, nom, prenom, mail, mdp);
				}
			} catch (Exception e) {
				System.err.println("Problème de récupération de l'utilisateur");
			}
		}
		return null;
	}


}
