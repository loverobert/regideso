package com.entite;

public class PointeProduction {

	private int id;
	private UniteProduction uniteProduction;
	private String dateLecPhi,dateLecPointe;
	private double energieActive,energieReactive,puissancePointe,cosPhi;
	
	
	
	public UniteProduction getUniteProduction() {
		return uniteProduction;
	}
	public void setUniteProduction(UniteProduction uniteProduction) {
		this.uniteProduction = uniteProduction;
	}
	public String getDateLecPhi() {
		return dateLecPhi;
	}
	public void setDateLecPhi(String dateLecPhi) {
		this.dateLecPhi = dateLecPhi;
	}
	public String getDateLecPointe() {
		return dateLecPointe;
	}
	public void setDateLecPointe(String dateLecPointe) {
		this.dateLecPointe = dateLecPointe;
	}
	public double getEnergieActive() {
		return energieActive;
	}
	public void setEnergieActive(double energieActive) {
		this.energieActive = energieActive;
	}
	public double getEnergieReactive() {
		return energieReactive;
	}
	public void setEnergieReactive(double energieReactive) {
		this.energieReactive = energieReactive;
	}
	public double getPuissancePointe() {
		return puissancePointe;
	}
	public void setPuissancePointe(double puissancePointe) {
		this.puissancePointe = puissancePointe;
	}
	public double getCosPhi() {
		return cosPhi;
	}
	public void setCosPhi(double cosPhi) {
		this.cosPhi = cosPhi;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	
	
}
