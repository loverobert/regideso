package com.entite;

import java.util.Date;

public class TableauDeBord {

	private int id,nbegpe,actifs;
	private String code,nomAbrege; 
	private float puiacti, puirea,puipte, cosphi;
	private Date datelecpointe;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getNbegpe() {
		return nbegpe;
	}
	public void setNbegpe(int nbegpe) {
		this.nbegpe = nbegpe;
	}
	public int getActifs() {
		return actifs;
	}
	public void setActifs(int actifs) {
		this.actifs = actifs;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getNomAbrege() {
		return nomAbrege;
	}
	public void setNomAbrege(String nomAbrege) {
		this.nomAbrege = nomAbrege;
	}
	 
	public float getPuiacti() {
		return puiacti;
	}
	public void setPuiacti(float puiacti) {
		this.puiacti = puiacti;
	}
	public float getPuirea() {
		return puirea;
	}
	public void setPuirea(float puirea) {
		this.puirea = puirea;
	}
	public float getPuipte() {
		return puipte;
	}
	public void setPuipte(float puipte) {
		this.puipte = puipte;
	}
	public float getCosphi() {
		return cosphi;
	}
	public void setCosphi(float cosphi) {
		this.cosphi = cosphi;
	}
	public Date getDatelecpointe() {
		return datelecpointe;
	}
	public void setDatelecpointe(Date datelecpointe) {
		this.datelecpointe = datelecpointe;
	}
	 
	
}
