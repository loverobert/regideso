package com.entite;

import java.util.Date;

public class EnteteProduction {

	private int id;
	private UniteProduction uniteProduction;
	private Date dateLecture;
	private double puissanceActive,puissanceReactive;

	public EnteteProduction() {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public UniteProduction getUniteProduction() {
		return uniteProduction;
	}

	public void setUniteProduction(UniteProduction uniteProduction) {
		this.uniteProduction = uniteProduction;
	}
	
	public Date getDateLecture() {
		return dateLecture;
	}

	public void setDateLecture(Date dateLecture) {
		this.dateLecture = dateLecture;
	}

	public double getPuissanceActive() {
		return puissanceActive;
	}

	public void setPuissanceActive(double puissanceActive) {
		this.puissanceActive = puissanceActive;
	}

	public double getPuissanceReactive() {
		return puissanceReactive;
	}

	public void setPuissanceReactive(double puissanceReactive) {
		this.puissanceReactive = puissanceReactive;
	}
}
