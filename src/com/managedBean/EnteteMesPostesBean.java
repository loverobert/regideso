package com.managedBean;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.SelectEvent;

import com.entite.EnteteMesPostes;
import com.entite.EnteteProduction;
import com.entite.Helper;
import com.entite.PosteMesure;
import com.persistence.EnteteMesPostesCRUD;
import com.persistence.EnteteProductionCRUD;
import com.persistence.PosteMesureCRUD;

@ManagedBean
@ViewScoped
public class EnteteMesPostesBean {

	private EnteteMesPostes enteteMesPostes, enteteMesPostesSelected;
	private List<EnteteMesPostes> enteteMesPostesList;
	private List<PosteMesure> posteMesures;
	private String datelectureSaisie;

	public EnteteMesPostesBean() {
		// TODO Auto-generated constructor stub
	}

	@PostConstruct
	public void init() {
		posteMesures = new ArrayList<>();
		enteteMesPostesList = new ArrayList<EnteteMesPostes>();
		enteteMesPostesList.addAll(EnteteMesPostesCRUD.getAllEMP());
		enteteMesPostes = new EnteteMesPostes();
		enteteMesPostesSelected = new EnteteMesPostes();
	}

	public void affect(SelectEvent event) {
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		enteteMesPostes = (EnteteMesPostes) event.getObject();
		System.out.println("j'affiche " + enteteMesPostes.getPosteMesure().getNatureMesure() + " et "
				+ enteteMesPostes.getPosteMesure().getId());
		datelectureSaisie = format.format(enteteMesPostes.getDateLec());
	}

	public void saveEMP() {
		int i = -1;
		System.out.println("l'entete id " + enteteMesPostes.getPosteMesure().getId());
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		try {
			enteteMesPostes.setDateLec(format.parse(datelectureSaisie));
			System.out.println("date lecture: " + enteteMesPostes.getDateLec());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			Helper.afficherMessage("Erreur", "Echec de la conversion de la date ", FacesMessage.SEVERITY_WARN);
			return;
		}

		if (enteteMesPostes.getId() == 0) {
			i = EnteteMesPostesCRUD.create(enteteMesPostes);
		} else {
			i = EnteteMesPostesCRUD.update(enteteMesPostes);
		}

		if (i > 0) {
			FacesContext facesContext = FacesContext.getCurrentInstance();
			facesContext.addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Réussite de l'opération", "Enregistrement réussi"));
			init();
		}
	}

	public List<PosteMesure> completePM(String query) {
		posteMesures.clear();
		posteMesures.addAll(PosteMesureCRUD.getAllPMWithString(query));
		return posteMesures;
	}

	public EnteteMesPostes getEnteteMesPostes() {
		return enteteMesPostes;
	}

	public void setEnteteMesPostes(EnteteMesPostes enteteMesPostes) {
		this.enteteMesPostes = enteteMesPostes;
	}

	public EnteteMesPostes getEnteteMesPostesSelected() {
		return enteteMesPostesSelected;
	}

	public void setEnteteMesPostesSelected(EnteteMesPostes enteteMesPostesSelected) {
		this.enteteMesPostesSelected = enteteMesPostesSelected;
	}

	public List<EnteteMesPostes> getEnteteMesPostesList() {
		return enteteMesPostesList;
	}

	public void setEnteteMesPostesList(List<EnteteMesPostes> enteteMesPostesList) {
		this.enteteMesPostesList = enteteMesPostesList;
	}

	public List<PosteMesure> getPosteMesures() {
		return posteMesures;
	}

	public void setPosteMesures(List<PosteMesure> posteMesures) {
		this.posteMesures = posteMesures;
	}

	public String getDatelectureSaisie() {
		return datelectureSaisie;
	}

	public void setDatelectureSaisie(String datelectureSaisie) {
		this.datelectureSaisie = datelectureSaisie;
	}

}
