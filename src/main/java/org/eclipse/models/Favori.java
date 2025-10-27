package org.eclipse.models;

import java.util.Objects;

public class Favori {
	
	private Integer id;
	private Utilisateur utilisateur;
	private Annonce annonce;
	
	
	public Favori(Integer id, Utilisateur utilisateur, Annonce annonce) {
		super();
		this.id = id;
		this.utilisateur = utilisateur;
		this.annonce = annonce;
	}


	public Favori(Utilisateur utilisateur, Annonce annonce) {
		this.utilisateur = utilisateur;
		this.annonce = annonce;
	}


	public Utilisateur getUtilisateur() {
		return utilisateur;
	}


	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}


	public Annonce getAnnonce() {
		return annonce;
	}


	public void setAnnonce(Annonce annonce) {
		this.annonce = annonce;
	}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	@Override
	public String toString() {
		return "Favori [utilisateur=" + utilisateur + ", annonce=" + annonce + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(annonce, utilisateur);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Favori other = (Favori) obj;
		return Objects.equals(annonce, other.annonce) && Objects.equals(utilisateur, other.utilisateur);
	}
	
	
	
	

}
