package com.persistence;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entite.PosteMesure;
import com.entite.PosteTransfo;

public class PosteMesureCRUD {

	public static int create(PosteMesure posteMesure) {
		String sql = "INSERT INTO niveauposte(id_poste,code,libelle,nature) VALUES(?,?,?,?)";
		int i = -1;
		i = InitializeConnection.changebd(sql, true, posteMesure.getPosteTransfo().getId(), posteMesure.getCode(),
				posteMesure.getLibelle(), posteMesure.getNatureMesure());

		return i;
	}

	public static int update(PosteMesure posteMesure) {
		String sql = "UPDATE niveauposte SET id_poste = ?,code = ?, libelle = ?, nature = ?  WHERE id = ?";
		int i = -1;
		i = InitializeConnection.changebd(sql, false, posteMesure.getPosteTransfo().getId(), posteMesure.getCode(),
				posteMesure.getLibelle(), posteMesure.getNatureMesure(), posteMesure.getId());
		return i;
	}

	public static List<PosteMesure> getAllUP() {
		List<PosteMesure> posteMesures = new ArrayList<PosteMesure>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM niveauposte";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					posteMesures.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteMesures;
	}

	public static PosteMesure getPosteMes(int id) {
		PosteMesure posteMesure = new PosteMesure();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM niveauposte where id = ?";

		resultSet = InitializeConnection.lireBd(sql,id);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					posteMesure = mapUP(resultSet);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteMesure;
	}
	public static List<PosteMesure> getAllPMWithString(String query) {
		List<PosteMesure> posteMesures = new ArrayList<PosteMesure>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM niveauposte WHERE libelle LIKE ?";
		query = "%" + query + "%";
		resultSet = InitializeConnection.lireBd(sql, query);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					posteMesures.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteMesures;
	}

	public static int delete(PosteTransfo posteTransfo) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM postehtmt WHERE id = ?";
		int i = -1;
		return i = InitializeConnection.changebd(sql, false, posteTransfo.getId());
	}

	private static PosteMesure mapUP(ResultSet resultSet) {
		PosteMesure posteMesure = null;
		if (resultSet != null) {
			posteMesure = new PosteMesure();
			try {
				posteMesure.setId(resultSet.getInt("id"));
				posteMesure.setPosteTransfo(PosteTransfoCRUD.getById(resultSet.getInt("id_poste")));
				posteMesure.setCode(resultSet.getString("code"));
				posteMesure.setLibelle(resultSet.getString("libelle"));
				posteMesure.setNatureMesure(resultSet.getInt("nature"));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteMesure;
	}

	private static PosteTransfo mapUP2(ResultSet resultSet) {
		PosteTransfo posteTransfo = null;
		if (resultSet != null) {
			posteTransfo = new PosteTransfo();
			try {
				posteTransfo.setId(resultSet.getInt("id"));
				posteTransfo.setCode(resultSet.getString("codPoste"));
				posteTransfo.setPoste(resultSet.getString("libPoste"));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteTransfo;
	}
}
