package com.managedBean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import com.entite.PosteTransfo;

@ManagedBean
@RequestScoped
public class ConvertTransfo implements Converter {

	@ManagedProperty(value = "#{posteMesureBean}")
	private PosteMesureBean posteMesureBean;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String string) {
		// TODO Auto-generated method stub
		PosteTransfo posteTransfo = null;
		if (string != null && !string.trim().isEmpty()) {

			int id = -1;
			id = Integer.parseInt(string);
			for (PosteTransfo pt : posteMesureBean.getPosteTransfoToSelect()) {
				if (pt.getId() == id)
					posteTransfo = pt;
			}
		}
		return posteTransfo;
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object object) {
		// TODO Auto-generated method stub
		String id = null;

		if (object != null) {
			id = ((PosteTransfo) object).getId() + "";
		}
		return id;
	}

	public PosteMesureBean getPosteMesureBean() {
		return posteMesureBean;
	}

	public void setPosteMesureBean(PosteMesureBean posteMesureBean) {
		this.posteMesureBean = posteMesureBean;
	}

}
