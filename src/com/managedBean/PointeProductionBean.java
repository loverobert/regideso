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
import com.entite.PointeProduction;
import com.entite.PosteTransfo;
import com.entite.UniteProduction;
import com.persistence.EnteteProductionCRUD;
import com.persistence.PointeProductionCRUD;
import com.persistence.PosteTransfoCRUD;
import com.persistence.UniteProductionCRUD;

@ManagedBean
@ViewScoped
public class PointeProductionBean {

	private List<UniteProduction> uniteProductions;
	private PointeProduction pointeProduction, pointeProductionSelected;
	private List<PointeProduction> pointeProductions;

	public PointeProductionBean() {
		// TODO Auto-generated constructor stub
	}

	@PostConstruct
	public void init() {
		pointeProduction = new PointeProduction();
		pointeProductions = new ArrayList<PointeProduction>();
		pointeProductions.addAll(PointeProductionCRUD.getAllPP());
		uniteProductions = new ArrayList<UniteProduction>();
		uniteProductions.addAll(UniteProductionCRUD.getAllUP());
	}

	public List<UniteProduction> completeUnite(String query) {
		uniteProductions.clear();
		uniteProductions.addAll(UniteProductionCRUD.getAllUPWithString(query));
		return uniteProductions;
	}

	public void affect(SelectEvent event) {
		pointeProduction.setUniteProduction((UniteProduction) event.getObject());
	}

	public void affect2(SelectEvent event) {
		pointeProduction = (PointeProduction) event.getObject();
	}
	public void savePointeProd() {
		int i = -1;
		SimpleDateFormat format2 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		try {
			date = format2.parse(pointeProduction.getDateLecPointe());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		pointeProduction.setDateLecPointe(format.format(date));
		if (pointeProduction.getId() == 0) {
			i = PointeProductionCRUD.create(pointeProduction);
		}

		else {
			i = PointeProductionCRUD.update(pointeProduction);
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

	public PointeProduction getPointeProduction() {
		return pointeProduction;
	}

	public void setPointeProduction(PointeProduction pointeProduction) {
		this.pointeProduction = pointeProduction;
	}

	public PointeProduction getPointeProductionSelected() {
		return pointeProductionSelected;
	}

	public void setPointeProductionSelected(PointeProduction pointeProductionSelected) {
		this.pointeProductionSelected = pointeProductionSelected;
	}

	public List<PointeProduction> getPointeProductions() {
		return pointeProductions;
	}

	public void setPointeProductions(List<PointeProduction> pointeProductions) {
		this.pointeProductions = pointeProductions;
	}
	
	public void genererPPDuJour() {
		pointeProduction = PointeProductionCRUD.getPPDuJour();
	}
	
}
