package com.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entite.PosteTransfo;
import com.entite.UniteProduction;

public class PosteTransfoCRUD {

	public static int create(PosteTransfo posteTransfo) {
		System.out.println("j'y arrive avec  " + posteTransfo.getCode() + " et " + posteTransfo.getPoste());
		String sql = "INSERT INTO postehtmt(codPoste,libPoste) VALUES(?,?)";
		int i = -1;
		i = InitializeConnection.changebd(sql, true, posteTransfo.getCode(), posteTransfo.getPoste());

		return i;
	}

	public static int update(PosteTransfo posteTransfo) {
		String sql = "UPDATE postehtmt SET codPoste = ?,libPoste = ? WHERE id = ?";
		int i = -1;
		i = InitializeConnection.changebd(sql, false, posteTransfo.getCode(), posteTransfo.getPoste(),posteTransfo.getId());
		return i;
	}

	public static List<PosteTransfo> getAllUP() {
		List<PosteTransfo> posteTransfos = new ArrayList<PosteTransfo>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM postehtmt";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					posteTransfos.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteTransfos;
	}

	public static List<PosteTransfo> getAllUPWithString(String query) {
		List<PosteTransfo> posteTransfos = new ArrayList<PosteTransfo>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM postehtmt WHERE libPoste LIKE ?";
		query = "%" + query + "%";
		resultSet = InitializeConnection.lireBd(sql, query);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					posteTransfos.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return posteTransfos;
	}

	public static int delete(PosteTransfo posteTransfo) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM postehtmt WHERE id = ?";
		int i = -1;
		return i = InitializeConnection.changebd(sql, false, posteTransfo.getId());
	}

	private static PosteTransfo mapUP(ResultSet resultSet) {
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

	public static PosteTransfo getById(int id) {
		// TODO Auto-generated method stub
		ResultSet resultSet = null;
		String sql = "SELECT * FROM postehtmt WHERE id = ?";
		PosteTransfo posteTransfo = null;

		resultSet = InitializeConnection.lireBd(sql, id);

		try {
			if (resultSet.next())
				posteTransfo = mapUP(resultSet);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return posteTransfo;
	}

}
