package com.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.entite.EnteteProduction;
import com.entite.PosteMesure;
import com.entite.PosteTransfo;
import com.entite.UniteProduction;

public class EnteteProductionCRUD {

	public static int create(EnteteProduction enteteProduction) {
		String sql = "INSERT INTO enteteproduction(id_UnPro,datlec,puissance_active,puissance_reactive)VALUES(?,?,?,?)";
		ResultSet resultSet = null;
		int i = -1;
		i = InitializeConnection.changebd(sql, true, enteteProduction.getUniteProduction().getId(),
				enteteProduction.getDateLecture(), enteteProduction.getPuissanceActive(),
				enteteProduction.getPuissanceReactive());
		return i;
	}

	public static int update(EnteteProduction enteteProduction) {
		String sql = "UPDATE enteteproduction SET id_UnPro = ?,datlec = ?,puissance_active = ?,puissance_reactive = ? WHERE id = ?";
		int i = -1;
		i = InitializeConnection.changebd(sql, false, enteteProduction.getUniteProduction().getId(),
				enteteProduction.getDateLecture(), enteteProduction.getPuissanceActive(),
				enteteProduction.getPuissanceReactive(),enteteProduction.getId());

		return i;
	}

	public static List<EnteteProduction> getAllEP() {
		List<EnteteProduction> enteteProductions = new ArrayList<EnteteProduction>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM enteteproduction";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					enteteProductions.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return enteteProductions;
	}

	public static int delete(UniteProduction uniteProduction) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM unitedeproduction WHERE id = ?";
		int i = -1;
		return i = InitializeConnection.changebd(sql, false, uniteProduction.getId());
	}

	private static EnteteProduction mapUP(ResultSet resultSet) {
		EnteteProduction enteteProduction = null;
		if (resultSet != null) {
			enteteProduction = new EnteteProduction();
			try {
				enteteProduction.setId(resultSet.getInt("id"));
				enteteProduction.setUniteProduction(UniteProductionCRUD.getUPById(resultSet.getInt("id_UnPro")));
				
				String dateLectureRecuperEEnString = resultSet.getString("datlec") ;
				SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm");
				Date dateLectureRecuperEEnDate = new Date() ;
				 
				try {
					dateLectureRecuperEEnDate = format.parse(dateLectureRecuperEEnString) ;
					System.out.println(dateLectureRecuperEEnString + "DateTime recupereee:=> " + dateLectureRecuperEEnDate);
					//enteteProduction.setDateLecture(dateLectureRecuperEEnDate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					System.out.println("Erreur conversion date "+ e.getMessage());
				}

				enteteProduction.setDateLecture(resultSet.getDate("datlec"));
				enteteProduction.setPuissanceActive(resultSet.getDouble("puissance_active"));
				enteteProduction.setPuissanceReactive(resultSet.getDouble("puissance_reactive"));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return enteteProduction;
	}
	
	public static List<EnteteProduction> getAllEPWithString(String query) {
		List<EnteteProduction> enteteProductions = new ArrayList<EnteteProduction>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM enteteproduction WHERE id LIKE ?";
		query = "%" + query + "%";
		resultSet = InitializeConnection.lireBd(sql, query);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					enteteProductions.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return enteteProductions;
	}
	

}
