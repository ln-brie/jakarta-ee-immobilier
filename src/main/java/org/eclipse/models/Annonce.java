package org.eclipse.models;

import java.util.Objects;

public class Annonce {
	
	private Integer id;
	private String titre;
	private String description;
	private double prix;
	private String ville;
	private Utilisateur utilisateur;
	
	
	public Annonce(Integer id, String titre, String description, double prix, String ville, Utilisateur utilisateur) {
		super();
		this.id = id;
		this.titre = titre;
		this.description = description;
		this.prix = prix;
		this.ville = ville;
		this.utilisateur = utilisateur;
	}

	public Annonce(String titre, String description, double prix, String ville, Utilisateur utilisateur) {
		super();
		this.titre = titre;
		this.description = description;
		this.prix = prix;
		this.ville = ville;
		this.utilisateur = utilisateur;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public String getVille() {
		return ville;
	}

	public void setVille(String ville) {
		this.ville = ville;
	}

	public Utilisateur getUtilisateur() {
		return utilisateur;
	}

	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return titre + " - " + ville + " - " + prix;
	}

	@Override
	public int hashCode() {
		return Objects.hash(description, prix, titre, utilisateur, ville);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Annonce other = (Annonce) obj;
		return Objects.equals(description, other.description)
				&& Double.doubleToLongBits(prix) == Double.doubleToLongBits(other.prix)
				&& Objects.equals(titre, other.titre) && Objects.equals(utilisateur, other.utilisateur)
				&& Objects.equals(ville, other.ville);
	}
	
	
	
	

}
