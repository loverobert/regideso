package com.persistence;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import com.entite.EnteteMesPostes;

public class EnteteMesPostesCRUD {

	public static int create(EnteteMesPostes enteteMesPostes) {
		String sql = "INSERT INTO lignemespostes(id_nivmes,date_lec,puiActi,puiRea,cosPhi,tensMes,courMes)VALUES(?,?,?,?,?,?,?)";
		int i = -1;
		i = InitializeConnection.changebd(sql, true, enteteMesPostes.getPosteMesure().getId(),
				enteteMesPostes.getDateLec(), enteteMesPostes.getPuissanceActive(),
				enteteMesPostes.getPuissanceReactive(), enteteMesPostes.getCosPhi(), enteteMesPostes.getTensionMesurE(),
				enteteMesPostes.getCourantMesurE());
		return i;
	}

	public static int update(EnteteMesPostes enteteMesPostes) {
		String sql = "UPDATE lignemespostes SET id_nivmes = ?,date_lec = ?,puiActi = ?,puiRea = ?,cosPhi = ?,tensMes = ?,courMes = ? WHERE id = ?";
		int i = -1;
		i = InitializeConnection.changebd(sql, false, enteteMesPostes.getPosteMesure().getId(),
				enteteMesPostes.getDateLec(), enteteMesPostes.getPuissanceActive(),
				enteteMesPostes.getPuissanceReactive(), enteteMesPostes.getCosPhi(), enteteMesPostes.getTensionMesurE(),
				enteteMesPostes.getCourantMesurE(),enteteMesPostes.getId());

		return i;
	}

	public static List<EnteteMesPostes> getAllEMP() {
		List<EnteteMesPostes> enteteMesPostes = new ArrayList<EnteteMesPostes>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM lignemespostes";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					enteteMesPostes.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return enteteMesPostes;
	}

	public static int delete(EnteteMesPostes enteteMesPostes) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM entetemespostes WHERE id = ?";
		int i = -1;
		return i = InitializeConnection.changebd(sql, false, enteteMesPostes.getId());
	}

	private static EnteteMesPostes mapUP(ResultSet resultSet) {
		EnteteMesPostes enteteMesPostes = null;
		if (resultSet != null) {
			enteteMesPostes = new EnteteMesPostes();
			try {
				enteteMesPostes.setId(resultSet.getInt("id"));
				enteteMesPostes.setPosteMesure(PosteMesureCRUD.getPosteMes(resultSet.getInt("id_nivmes")));
				
				String dateLectureRecuperEEnString = resultSet.getString("date_lec") ;
				SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.FRENCH);
				Date dateLectureRecuperEEnDate = new Date() ;
				
				try {
					dateLectureRecuperEEnDate = format.parse(dateLectureRecuperEEnString) ;
					System.out.println(dateLectureRecuperEEnString + " DateTime recupereee:=> " + dateLectureRecuperEEnDate);
					//enteteProduction.setDateLecture(dateLectureRecuperEEnDate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				enteteMesPostes.setDateLec(dateLectureRecuperEEnDate);
				//enteteMesPostes.setDateLec(resultSet.getDate("datlec"));
				
				enteteMesPostes.setPuissanceActive(resultSet.getDouble("puiActi"));
				enteteMesPostes.setPuissanceReactive(resultSet.getDouble("puiRea"));
				enteteMesPostes.setCosPhi(resultSet.getDouble("cosPhi"));
				enteteMesPostes.setTensionMesurE(resultSet.getDouble("tensMes"));
				enteteMesPostes.setCourantMesurE(resultSet.getDouble("courMes"));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return enteteMesPostes;
	}

	public static EnteteMesPostes getEnteteMesposte(int id) {
		EnteteMesPostes enteteMesPostes = new EnteteMesPostes();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM entetemespostes where id = ?";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					enteteMesPostes = mapUP(resultSet);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return enteteMesPostes;
	}
}
