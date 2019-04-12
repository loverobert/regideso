package com.managedBean;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.SelectEvent;

import com.entite.PosteTransfo;
import com.entite.UniteProduction;
import com.persistence.PosteTransfoCRUD;

@ManagedBean
@ViewScoped
public class PosteTransfoBean {

	private PosteTransfo posteTransfo, posteSelected;
	private List<PosteTransfo> posteTransfos;

	public PosteTransfoBean() {
		// TODO Auto-generated constructor stub
	}

	@PostConstruct
	public void init() {

		posteTransfo = new PosteTransfo();
		posteTransfos = new ArrayList<PosteTransfo>();
		posteTransfos.addAll(PosteTransfoCRUD.getAllUP());
	}

	public void savePosteTransfo() {
		int i = -1;
		if (posteTransfo.getId() == 0)
			i = PosteTransfoCRUD.create(posteTransfo);
		else
			i = PosteTransfoCRUD.update(posteTransfo);
		if (i > 0)
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", "Opération réussie"));
		init();
	}

	public void affect(SelectEvent event) {
		posteTransfo = (PosteTransfo) event.getObject();
	}
	public void supprimer() {
		if (posteTransfo.getId() == 0) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Avertissement", "Aucune unité de production séléctionnée"));
		} else {
			if (PosteTransfoCRUD.delete(posteTransfo) > 0)
				FacesContext.getCurrentInstance().addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", "Unité de production supprimée"));
			posteTransfo = new PosteTransfo();
		}
		init();
	}

	public PosteTransfo getPosteTransfo() {
		return posteTransfo;
	}

	public void setPosteTransfo(PosteTransfo posteTransfo) {
		this.posteTransfo = posteTransfo;
	}

	public List<PosteTransfo> getPosteTransfos() {
		return posteTransfos;
	}

	public void setPosteTransfos(List<PosteTransfo> posteTransfos) {
		this.posteTransfos = posteTransfos;
	}

	public PosteTransfo getPosteSelected() {
		return posteSelected;
	}

	public void setPosteSelected(PosteTransfo posteSelected) {
		this.posteSelected = posteSelected;
	}

}
