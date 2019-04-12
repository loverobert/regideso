package com.managedBean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import com.entite.PosteMesure;
import com.entite.PosteTransfo;
import com.persistence.PosteMesureCRUD;

@ManagedBean
@RequestScoped
public class ConvertPosteMesure implements Converter {

	@ManagedProperty(value = "#{enteteMesPostesBean}")
	private EnteteMesPostesBean enteteMesPostesBean;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String string) {
		// TODO Auto-generated method stub
		PosteMesure posteMesure = null;
		if (string != null && !string.trim().isEmpty()) {

			int id = -1;
			id = Integer.parseInt(string);
			for (PosteMesure pm : enteteMesPostesBean.getPosteMesures()) {
				if (pm.getId() == id)
					posteMesure = pm;
			}
			if(posteMesure == null){
				posteMesure = PosteMesureCRUD.getPosteMes(id);
			}
		}
		return posteMesure;
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object object) {
		// TODO Auto-generated method stub
		String id = null;

		if (object != null) {
			id = ((PosteMesure) object).getId() + "";
		}
		return id;
	}

	public EnteteMesPostesBean getEnteteMesPostesBean() {
		return enteteMesPostesBean;
	}

	public void setEnteteMesPostesBean(EnteteMesPostesBean enteteMesPostesBean) {
		this.enteteMesPostesBean = enteteMesPostesBean;
	}

}
