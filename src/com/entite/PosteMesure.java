package com.entite;

public class PosteMesure {

	int id;
	PosteTransfo posteTransfo;
	String code, libelle;
	int natureMesure;

	public PosteMesure() {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public PosteTransfo getPosteTransfo() {
		return posteTransfo;
	}

	public void setPosteTransfo(PosteTransfo posteTransfo) {
		this.posteTransfo = posteTransfo;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getLibelle() {
		return libelle;
	}

	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}

	public int getNatureMesure() {
		return natureMesure;
	}

	public void setNatureMesure(int natureMesure) {
		this.natureMesure = natureMesure;
	}

}
