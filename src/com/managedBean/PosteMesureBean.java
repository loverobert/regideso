package com.managedBean;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.event.SelectEvent;

import com.entite.PosteMesure;
import com.entite.PosteTransfo;
import com.persistence.PosteMesureCRUD;
import com.persistence.PosteTransfoCRUD;

@ManagedBean
@ViewScoped
public class PosteMesureBean {

	private PosteMesure posteMesure, posteMesureSelected;
	private List<PosteMesure> posteMesures;
	private List<PosteTransfo> posteTransfoToSelect;

	public PosteMesureBean() {
		// TODO Auto-generated constructsor stub
		posteMesure = new PosteMesure();
	}

	@PostConstruct
	public void init() {
		posteTransfoToSelect = new ArrayList<>();
		posteTransfoToSelect = PosteTransfoCRUD.getAllUP();
		posteMesures = new ArrayList<PosteMesure>();
		posteMesures.addAll(PosteMesureCRUD.getAllUP());
	}

	public List<PosteTransfo> completePoste(String query) {
		posteTransfoToSelect.clear();
		posteTransfoToSelect.addAll(PosteTransfoCRUD.getAllUPWithString(query));
		return posteTransfoToSelect;
	}

	public void affectPoste(SelectEvent event) {
		System.out.println("poste de mesure " + posteMesure.getPosteTransfo().getPoste());
		posteMesure.setPosteTransfo((PosteTransfo) event.getObject());

	}

	public void savePosteMesure() {
		int i = -1;
		if (posteMesure.getId() == 0) {
			i = PosteMesureCRUD.create(posteMesure);
			if (i > 0)
				FacesContext.getCurrentInstance().addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_INFO, "Information", "Nouveau mesure enregistrée"));
		}
		init();
	}

	public PosteMesure getPosteMesure() {
		return posteMesure;
	}

	public void setPosteMesure(PosteMesure posteMesure) {
		this.posteMesure = posteMesure;
	}

	public List<PosteMesure> getPosteMesures() {
		return posteMesures;
	}

	public void setPosteMesures(List<PosteMesure> posteMesures) {
		this.posteMesures = posteMesures;
	}

	public PosteMesure getPosteMesureSelected() {
		return posteMesureSelected;
	}

	public void setPosteMesureSelected(PosteMesure posteMesureSelected) {
		this.posteMesureSelected = posteMesureSelected;
	}

	public List<PosteTransfo> getPosteTransfoToSelect() {
		return posteTransfoToSelect;
	}

	public void setPosteTransfoToSelect(List<PosteTransfo> posteTransfoToSelect) {
		this.posteTransfoToSelect = posteTransfoToSelect;
	}

}
