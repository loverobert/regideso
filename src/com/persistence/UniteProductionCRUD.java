package com.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entite.PosteTransfo;
import com.entite.UniteProduction;

public class UniteProductionCRUD {

	public static int create(UniteProduction uniteProduction) {
		String sql = "INSERT INTO unitedeproduction(codUnPro,libUnPro,libUnAbg,carUnPro,puiMax,nbrGrpe,actif) VALUES(?,?,?,?,?,?,?)";
		ResultSet resultSet = null;
		int i = -1;
		i = InitializeConnection.changebd(sql, true, uniteProduction.getCode(), uniteProduction.getLibllUP(),
				uniteProduction.getLibllUPA(), uniteProduction.getCaracteristique(), uniteProduction.getPuissanceMax(),
				uniteProduction.getNbegpe(), uniteProduction.getActifs());

		return i;
	}

	public static int update(UniteProduction uniteProduction) {
		String sql = "UPDATE unitedeproduction SET codUnPro = ?,libUnPro = ?,libUnAbg = ?,carUnPro = ?,puiMax = ?,nbrGrpe = ?,actif = ? WHERE id = ?";
		int i = -1;
		i = InitializeConnection.changebd(sql, false, uniteProduction.getCode(), uniteProduction.getLibllUP(),
				uniteProduction.getLibllUPA(), uniteProduction.getCaracteristique(), uniteProduction.getPuissanceMax(),
				uniteProduction.getNbegpe(), uniteProduction.getActifs(), uniteProduction.getId());

		return i;
	}

	public static UniteProduction getUPById(int id) {
		UniteProduction uniteProduction = new UniteProduction();
		ResultSet resultSet = null;
		PreparedStatement preparedStatement = null;
		String sql = "SELECT * FROM unitedeproduction WHERE id = ?";

		resultSet = InitializeConnection.lireBd(sql,id);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					uniteProduction = mapUP(resultSet);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return uniteProduction;
	}

	public static List<UniteProduction> getAllUP() {
		List<UniteProduction> uniteProductions = new ArrayList<UniteProduction>();
		ResultSet resultSet = null;
		PreparedStatement preparedStatement = null;
		String sql = "SELECT * FROM unitedeproduction";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					uniteProductions.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return uniteProductions;
	}

	public static List<UniteProduction> getAllUPWithString(String query) {
		List<UniteProduction> uniteProductions = new ArrayList<UniteProduction>();
		ResultSet resultSet = null;
		PreparedStatement preparedStatement = null;
		String sql = "SELECT * FROM unitedeproduction WHERE libUnPro LIKE ?";
		query = "%" + query + "%";
		resultSet = InitializeConnection.lireBd(sql, query);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					uniteProductions.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return uniteProductions;
	}

	public static int delete(UniteProduction uniteProduction) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM unitedeproduction WHERE id = ?";
		int i = -1;
		return i = InitializeConnection.changebd(sql, false, uniteProduction.getId());
	}

	private static UniteProduction mapUP(ResultSet resultSet) {
		UniteProduction uniteProduction = null;
		if (resultSet != null) {
			uniteProduction = new UniteProduction();
			try {
				uniteProduction.setId(resultSet.getInt("id"));
				uniteProduction.setCode(resultSet.getString("codUnPro"));
				uniteProduction.setLibllUP(resultSet.getString("libUnPro"));
				uniteProduction.setLibllUPA(resultSet.getString("libUnAbg"));
				uniteProduction.setCaracteristique(resultSet.getString("carUnPro"));
				uniteProduction.setPuissanceMax(resultSet.getFloat("puiMax"));
				uniteProduction.setNbegpe(resultSet.getInt("nbrGrpe"));
				uniteProduction.setActifs(resultSet.getInt("actif"));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return uniteProduction;
	}

}
