package com.managedBean;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.SelectEvent;

import com.entite.UniteProduction;
import com.persistence.UniteProductionCRUD;

@ManagedBean
@ViewScoped
public class UniteProductionBean {

	private UniteProduction uniteProduction, upSelected;
	private List<UniteProduction> uniteProductions;

	public UniteProductionBean() {
		// TODO Auto-generated constructor stub
	}

	@PostConstruct
	public void init() {
		uniteProductions = new ArrayList<UniteProduction>();
		uniteProductions.addAll(UniteProductionCRUD.getAllUP());
		uniteProduction = new UniteProduction();
	}

	public void saveUniteProd() {
		int i = -1;
		if (uniteProduction.getId() == 0)
			i = UniteProductionCRUD.create(uniteProduction);
		else
			i = UniteProductionCRUD.update(uniteProduction);
		if (i > 0)
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", "Opération réussie"));
		init();
	}

	public void supprimer() {
		if (uniteProduction.getId() == 0) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Avertissement", "Aucune unité de production séléctionnée"));
		} else {
			if (UniteProductionCRUD.delete(uniteProduction) > 0)
				FacesContext.getCurrentInstance().addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", "Unité de production supprimée"));
		      uniteProduction = new UniteProduction();
		}
	}

	public void affect(SelectEvent event) {
		uniteProduction = (UniteProduction) event.getObject();
	}

	public UniteProduction getUniteProduction() {
		return uniteProduction;
	}

	public void setUniteProduction(UniteProduction uniteProduction) {
		this.uniteProduction = uniteProduction;
	}

	public List<UniteProduction> getUniteProductions() {
		return uniteProductions;
	}

	public void setUniteProductions(List<UniteProduction> uniteProductions) {
		this.uniteProductions = uniteProductions;
	}

	public UniteProduction getUpSelected() {
		return upSelected;
	}

	public void setUpSelected(UniteProduction upSelected) {
		this.upSelected = upSelected;
	}

}
