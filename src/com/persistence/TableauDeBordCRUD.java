package com.persistence;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entite.TableauDeBord;
import com.entite.UniteProduction;
//Puisque la classe java ProductionPointe itaraba creE, ndihojeje guca kuri package yayo

public class TableauDeBordCRUD {
 
 

	public static List<TableauDeBord> getTableauDeBord() {
		List<TableauDeBord> tableauDeBord = new ArrayList<TableauDeBord>();
		ResultSet resultSet = null;
		String sql = "SELECT unitedeproduction.codunpro, unitedeproduction.libunabg, productionpointe.datlecpointe, productionpointe.puiacti, productionpointe.puirea,productionpointe.puipte, productionpointe.cosphi from unitedeproduction inner join productionpointe on unitedeproduction.id = productionpointe.id_unpro";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					tableauDeBord.add(0, mapTB(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return tableauDeBord;
	}
  
	private static TableauDeBord mapTB(ResultSet resultSet) {
		TableauDeBord tableauDeBord = null;
		if (resultSet != null) {
			tableauDeBord = new TableauDeBord();
			try {
				tableauDeBord.setCode(resultSet.getString("codunpro"));
				tableauDeBord.setNomAbrege(resultSet.getString("libunabg"));
				tableauDeBord.setDatelecpointe(resultSet.getDate("datlecpointe"));
				tableauDeBord.setPuiacti(resultSet.getFloat("puiacti"));
				tableauDeBord.setPuirea(resultSet.getFloat("puirea"));
				tableauDeBord.setPuipte(resultSet.getFloat("puipte"));
				tableauDeBord.setCosphi(resultSet.getFloat("cosphi"));
				//posteMesure.setPosteTransfo(PosteTransfoCRUD.getById(resultSet.getInt("id_poste")));
			 
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return tableauDeBord;
	}
 
}
