package com.managedBean;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.SelectEvent;

import com.entite.EnteteProduction;
import com.entite.Helper;
import com.entite.PosteTransfo;
import com.entite.UniteProduction;
import com.persistence.EnteteProductionCRUD;
import com.persistence.PosteTransfoCRUD;
import com.persistence.UniteProductionCRUD;

@ManagedBean
@ViewScoped
public class EnteteProductionBean {

	private List<UniteProduction> uniteProductions;
	private EnteteProduction enteteProduction, enteteProductionSelected;
	private List<EnteteProduction> enteteProductions;
	private String datelectureSaisie;

	public EnteteProductionBean() {
		// TODO Auto-generated constructor stub
	}

	@PostConstruct
	public void init() {
		enteteProduction = new EnteteProduction();
		uniteProductions = new ArrayList<UniteProduction>();
		uniteProductions.addAll(UniteProductionCRUD.getAllUP());
		enteteProductions = new ArrayList<EnteteProduction>();
		enteteProductions.addAll(EnteteProductionCRUD.getAllEP());
	}

	public List<UniteProduction> completePoste(String query) {
		uniteProductions.clear();
		uniteProductions.addAll(UniteProductionCRUD.getAllUPWithString(query));
		return uniteProductions;
	}

	public void affect(SelectEvent event) {
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		enteteProduction = (EnteteProduction) event.getObject();
		System.out.println("j'affiche "+enteteProduction.getDateLecture());
		datelectureSaisie = format.format(enteteProduction.getDateLecture());
	}

	public void saveEnteteProd() {
		int i = -1;
		System.out.println("l'entete id " + enteteProduction.getUniteProduction().getId());
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		try {
			enteteProduction.setDateLecture(format.parse(datelectureSaisie));
			System.out.println("date lecture: " + enteteProduction.getDateLecture());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			Helper.afficherMessage("Erreur", "Echec de la conversion de la date ", FacesMessage.SEVERITY_WARN);
			return;
		}

		if (enteteProduction.getId() == 0) {
			i = EnteteProductionCRUD.create(enteteProduction);
		}

		else {
			i = EnteteProductionCRUD.update(enteteProduction);
		}

		if (i > 0) {
			FacesContext facesContext = FacesContext.getCurrentInstance();
			facesContext.addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Réussite de l'opération", "Enregistrement réussi"));
			init();
		}

	}

	public List<UniteProduction> getUniteProductions() {
		return uniteProductions;
	}

	public void setUniteProductions(List<UniteProduction> uniteProductions) {
		this.uniteProductions = uniteProductions;
	}

	public String getDatelectureSaisie() {
		return datelectureSaisie;
	}

	public void setDatelectureSaisie(String datelectureSaisie) {
		this.datelectureSaisie = datelectureSaisie;
	}

	public EnteteProduction getEnteteProduction() {
		return enteteProduction;
	}

	public void setEnteteProduction(EnteteProduction enteteProduction) {
		this.enteteProduction = enteteProduction;
	}

	public EnteteProduction getEnteteProductionSelected() {
		return enteteProductionSelected;
	}

	public void setEnteteProductionSelected(EnteteProduction enteteProductionSelected) {
		this.enteteProductionSelected = enteteProductionSelected;
	}

	public List<EnteteProduction> getEnteteProductions() {
		return enteteProductions;
	}

	public void setEnteteProductions(List<EnteteProduction> enteteProductions) {
		this.enteteProductions = enteteProductions;
	}
}
