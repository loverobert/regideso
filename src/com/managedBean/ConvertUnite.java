package com.managedBean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import com.entite.UniteProduction;
import com.persistence.UniteProductionCRUD;

@ManagedBean
@ViewScoped
public class ConvertUnite implements Converter {

	@ManagedProperty(value = "#{enteteProductionBean}")
	private EnteteProductionBean enteteProductionBean;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String string) {
		// TODO Auto-generated method stub
		UniteProduction uniteProduction = null;
		int id = -1;
		if (string != null && !string.trim().isEmpty()) {
			id = Integer.parseInt(string);
			for (UniteProduction up : enteteProductionBean.getUniteProductions()) {

				if (up.getId() == id) {
					uniteProduction = up;
				}
			}
			
			if(uniteProduction == null)
				uniteProduction = UniteProductionCRUD.getUPById(id);
		}
		return uniteProduction;
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object object) {
		// TODO Auto-generated method stub
		String id = null;

		if (object != null) {
			id = ((UniteProduction) object).getId() + "";
		}
		return id;
	}

	public EnteteProductionBean getEnteteProductionBean() {
		return enteteProductionBean;
	}

	public void setEnteteProductionBean(EnteteProductionBean enteteProductionBean) {
		this.enteteProductionBean = enteteProductionBean;
	}

}
