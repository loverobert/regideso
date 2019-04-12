package com.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.entite.Utilisateur;

public class InitializeConnection {

	private static Connection connection;
	private static String message;

	public static void createConnection() {

		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Echec chargement de pilote");
		}

		if (connection == null) {
			try {
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/prodelec", "root", "");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println("Echec de la connexion au serveur.Vérifiez les paramètres de connexion.");
			}
		}
	}

	public static ResultSet lireBd(String query, Object... parametres) {

		ResultSet resultSet = null;
		PreparedStatement preparedStatement = null;

		createConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			for (int i = 0; i < parametres.length; i++) {
				preparedStatement.setObject(i + 1, parametres[i]);

			}
			resultSet = preparedStatement.executeQuery();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return resultSet;
	}

	public static int changebd(String query, boolean returnId, Object... parametres) {
		Integer id = null;
		ResultSet resultSet;
		int n = 0;
		PreparedStatement preparedStatement = null;

		createConnection();
		try {
			preparedStatement = connection.prepareStatement(query,
					returnId ? Statement.RETURN_GENERATED_KEYS : Statement.NO_GENERATED_KEYS);
			for (int i = 0; i < parametres.length; i++) {
				preparedStatement.setObject(i + 1, parametres[i]);

			}
			n = preparedStatement.executeUpdate();
			if (returnId) {
				resultSet = preparedStatement.getGeneratedKeys();

				if (resultSet != null)
					while (resultSet.next()) {
						id = resultSet.getInt(1);
					}
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (returnId)
			return id;
		else
			return n;

	}

	public static int changebd2(String query, Object... parametres) {
		Integer id = null;
		ResultSet resultSet;
		int n = 0;
		PreparedStatement preparedStatement = null;

		createConnection();
		try {
			preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
			for (int i = 0; i < parametres.length; i++) {
				preparedStatement.setObject(i + 1, parametres[i]);

			}
			n = preparedStatement.executeUpdate();
			resultSet = preparedStatement.getGeneratedKeys();

			if (resultSet != null)
				while (resultSet.next()) {
					id = resultSet.getInt(1);
				}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return id;

	}

	public static int changebdBis(String query, Object... parametres) {
		int n = 0;
		PreparedStatement preparedStatement = null;

		createConnection();
		try {
			preparedStatement = connection.prepareStatement(query, Statement.NO_GENERATED_KEYS);
			for (int i = 0; i < parametres.length; i++) {
				preparedStatement.setObject(i + 1, parametres[i]);
			}
			n = preparedStatement.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return n;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ResultSet resultSet = lireBd("Select * from utilisateur where id = ? ", 2);
		Utilisateur utilisateur = new Utilisateur();
		try {
			if (resultSet.next()) {
				System.out.println("Le rsultat n'est pas null");
				utilisateur.setNom(resultSet.getString("nom"));
				System.out.println("Terminer sans exception avec " + utilisateur.getNom());
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		return connection;
	}

	public static void setConnection(Connection connection) {
		InitializeConnection.connection = connection;
	}

}
