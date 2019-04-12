package com.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import com.entite.EnteteProduction;
import com.entite.PointeProduction;
import com.entite.PosteTransfo;
import com.entite.UniteProduction;

public class PointeProductionCRUD {

	public static int create(PointeProduction pointeProduction) {
		String sql = "INSERT INTO productionpointe(id_UnPro,datlecpointe,puiActi,puiRea,puiPte,cosPhi,datelecphi)VALUES(?,?,?,?,?,?,?)";
		ResultSet resultSet = null;
		int i = -1;
		i = InitializeConnection.changebd(sql, true, pointeProduction.getUniteProduction().getId(),
				pointeProduction.getDateLecPointe(), pointeProduction.getEnergieActive(),
				pointeProduction.getEnergieReactive(), pointeProduction.getPuissancePointe(),
				pointeProduction.getCosPhi(), pointeProduction.getDateLecPhi());
		return i;
	}

	public static int update(PointeProduction pointeProduction) {
		String sql = "UPDATE productionpointe SET id_UnPro = ?,datlec = ?,puissance_active = ?,puissance_reactive = ? WHERE id = ?";
		int i = -1;
		i = InitializeConnection.changebd(sql, false, pointeProduction.getUniteProduction().getId(),
				pointeProduction.getDateLecPointe(), pointeProduction.getEnergieActive(),
				pointeProduction.getEnergieReactive(), pointeProduction.getPuissancePointe(),
				pointeProduction.getCosPhi(), pointeProduction.getDateLecPhi());

		return i;
	}

	public static List<PointeProduction> getAllPP() {
		List<PointeProduction> pointeProductions = new ArrayList<PointeProduction>();
		ResultSet resultSet = null;
		String sql = "SELECT * FROM productionpointe";

		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null) {
			try {
				while (resultSet.next()) {
					pointeProductions.add(0, mapUP(resultSet));
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return pointeProductions;
	}
	
	public static PointeProduction getPPDuJour() {
		System.out.println("Entree ds la fct");
		PointeProduction pointeProductions = new PointeProduction();
		ResultSet resultSet = null;
		//String sql = "SELECT * FROM enteteproduction where puissance_active = (SELECT max(puissance_active) FROM enteteproduction)";
        
		String sql = "SELECT unitedeproduction.id, enteteproduction.puissance_active, enteteproduction.puissance_reactive, enteteproduction.datlec  FROM unitedeproduction inner join enteteproduction  on unitedeproduction.id = enteteproduction.id_unpro  where enteteproduction.puissance_active = (SELECT max(puissance_active) FROM enteteproduction)" ;
		
		resultSet = InitializeConnection.lireBd(sql);

		if (resultSet != null)
			try {
				while (resultSet.next()) {
					//pointeProductions.add(0, mapUP(resultSet));
				 
					double puissActi = 0, puissReact = 0;
					String UPLibelle ;
					//UPLibelle = resultSet.getString("libunpro") ;
					
					puissActi = resultSet.getDouble("puissance_active") ;
					puissReact = resultSet.getDouble("puissance_reactive") ;
					System.out.println(puissActi);
					pointeProductions.setUniteProduction(UniteProductionCRUD.getUPById(resultSet.getInt("id")));
					pointeProductions.setEnergieActive(puissActi);
					pointeProductions.setEnergieReactive(puissReact);
					
					SimpleDateFormat format2 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
					SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
					Date dateRecupere = new Date() ;
					try {
						dateRecupere = format.parse(resultSet.getString("datlec")) ;
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					pointeProductions.setDateLecPointe(format2.format(dateRecupere));
					
					
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return pointeProductions ;
		}

	public static int delete(UniteProduction uniteProduction) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM unitedeproduction WHERE id = ?";
		int i = -1;
		return i = InitializeConnection.changebd(sql, false, uniteProduction.getId());
	}

	private static PointeProduction mapUP(ResultSet resultSet) {
		PointeProduction pointeProduction = null;
		if (resultSet != null) {
			pointeProduction = new PointeProduction();
			try {
				pointeProduction.setId(resultSet.getInt("id"));
				pointeProduction.setUniteProduction(UniteProductionCRUD.getUPById(resultSet.getInt("id_UnPro")));
				pointeProduction.setDateLecPointe(resultSet.getString("datlecpointe"));
				pointeProduction.setPuissancePointe(resultSet.getDouble("puiPte"));
				pointeProduction.setEnergieActive(resultSet.getDouble("puiActi"));
				pointeProduction.setEnergieReactive(resultSet.getDouble("puiRea"));
				pointeProduction.setCosPhi(resultSet.getDouble("cosPhi"));
				pointeProduction.setDateLecPhi(resultSet.getString("datelecphi"));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return pointeProduction;
	}

}
