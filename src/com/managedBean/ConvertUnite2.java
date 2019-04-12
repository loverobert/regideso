package com.managedBean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import com.entite.UniteProduction;

@ManagedBean
@ViewScoped
public class ConvertUnite2 implements Converter {

	@ManagedProperty(value = "#{pointeProductionBean}")
	private PointeProductionBean pointeProductionBean;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String string) {
		// TODO Auto-generated method stub
		UniteProduction uniteProduction = null;
		int id = -1;
		if (string != null && !string.trim().isEmpty()) {
			id = Integer.parseInt(string);
			for (UniteProduction up : pointeProductionBean.getUniteProductions()) {

				if (up.getId() == id) {
					uniteProduction = up;
				}
			}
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

	public PointeProductionBean getPointeProductionBean() {
		return pointeProductionBean;
	}

	public void setPointeProductionBean(PointeProductionBean pointeProductionBean) {
		this.pointeProductionBean = pointeProductionBean;
	}
}
