package com.entite;

import java.util.Date;

public class EnteteMesPostes {

	private int id;
	private PosteMesure posteMesure;
	private Date dateLec;
	private double puissanceActive, puissanceReactive, cosPhi, tensionMesurE, courantMesurE;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public PosteMesure getPosteMesure() {
		return posteMesure;
	}

	public void setPosteMesure(PosteMesure posteMesure) {
		this.posteMesure = posteMesure;
	}

	public Date getDateLec() {
		return dateLec;
	}

	public void setDateLec(Date dateLec) {
		this.dateLec = dateLec;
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

	public double getCosPhi() {
		return cosPhi;
	}

	public void setCosPhi(double cosPhi) {
		this.cosPhi = cosPhi;
	}

	public double getTensionMesurE() {
		return tensionMesurE;
	}

	public void setTensionMesurE(double tensionMesurE) {
		this.tensionMesurE = tensionMesurE;
	}

	public double getCourantMesurE() {
		return courantMesurE;
	}

	public void setCourantMesurE(double courantMesurE) {
		this.courantMesurE = courantMesurE;
	}

}
