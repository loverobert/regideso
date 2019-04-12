package com.managedBean;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.SelectEvent;

import com.entite.TableauDeBord;
import com.persistence.TableauDeBordCRUD;

@ManagedBean
@ViewScoped
public class TableauDeBordBean {

 
	private List<TableauDeBord> tableauDeBordListe;

	public TableauDeBordBean() {
		// TODO Auto-generated constructor stub
	}

	@PostConstruct
	public void init() {
		tableauDeBordListe = new ArrayList<TableauDeBord>();
		//uniteProductions.addAll(UniteProductionCRUD.getAllUP());
		tableauDeBordListe.addAll(TableauDeBordCRUD.getTableauDeBord());
	 
	}

	public List<TableauDeBord> getTableauDeBordListe() {
		return tableauDeBordListe;
	}

	public void setTableauDeBordListe(List<TableauDeBord> tableauDeBordListe) {
		this.tableauDeBordListe = tableauDeBordListe;
	}

	 
}
