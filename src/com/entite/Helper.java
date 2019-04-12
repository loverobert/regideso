/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.entite;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

import org.primefaces.event.FileUploadEvent;

@SuppressWarnings("deprecation")
public class Helper {

	public static Date stringTodate(String dte) {
		Date d = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyy");
		try {
			d = formatter.parse(dte);
		} catch (ParseException e) {

			e.printStackTrace();
		}

		return d;
	}

	public static Date toDate(int year, int month, int day) {
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.YEAR, year);
		cal.set(Calendar.MONTH, month - 1);
		cal.set(Calendar.DAY_OF_MONTH, day);
		return cal.getTime();
	}

	public static String convertDate(java.util.Date date, boolean formatfr) {
		SimpleDateFormat fmt = null;
		if (formatfr) {
			fmt = new SimpleDateFormat("dd-MM-yyyy");
		} else {
			fmt = new SimpleDateFormat("yyyy-MM-dd");
		}

		if (date != null) {
			String myDate = fmt.format(date);
			return myDate;
		} else
			return "";

	}

	public static String convertDate(java.util.Date date) {

		SimpleDateFormat fmt = null;
		fmt = new SimpleDateFormat("dd/MM/yyyy");

		if (date != null) {
			String myDate = fmt.format(date);
			return myDate;
		} else
			return "";

	}

	public static int getMonthFromDate(Date date) {
		String mois = convertDate(date, true).split("-")[1];
		int m = Integer.valueOf(mois);
		return m;

	}

	public static String getLetter(String referenceLetter, boolean next, boolean before) {
		String ltr = "";
		String[] lettre = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R",
				"S", "T", "U", "V", "W", "X", "Y", "Z" };
		if (referenceLetter != "") {
			for (int i = 0; i < lettre.length; i++) {
				if (referenceLetter.equals(lettre[i])) {
					if (next && i + 1 < lettre.length) {
						ltr = lettre[i + 1];

					}
					if (before && i - 1 >= 0) {
						ltr = lettre[i - 1];

					}
				}

			}

		}
		return ltr;
	}

	public static String getMoisDateEnTouteLettre(String date) {
		String myDate = "";

		if (date != null) {
			String dates[] = date.split("-");
			int v = Integer.parseInt(dates[1]);
			switch (v) {
			case 1:
				myDate = dates[0] + "-Janvier-" + dates[2];
				break;
			case 2:
				myDate = dates[0] + "-Février-" + dates[2];
				break;
			case 3:
				myDate = dates[0] + "-Mars-" + dates[2];
				break;
			case 4:
				myDate = dates[0] + "-Avril-" + dates[2];
				break;
			case 5:
				myDate = dates[0] + "-Mai-" + dates[2];
				break;
			case 6:
				myDate = dates[0] + "-Juin-" + dates[2];
				break;
			case 7:
				myDate = dates[0] + "-Juillet-" + dates[2];
				break;
			case 8:
				myDate = dates[0] + "-Août-" + dates[2];
				break;
			case 9:
				myDate = dates[0] + "-Septembre-" + dates[2];
				break;
			case 10:
				myDate = dates[0] + "-Octobre-" + dates[2];
				break;
			case 11:
				myDate = dates[0] + "-Novembre-" + dates[2];
				break;
			case 12:
				myDate = dates[0] + "-Décembre-" + dates[2];
				break;
			}
		}
		return myDate;
	}

	public static String getMoisEnTouteLettre(int mois) {

		String myMois = "";
		switch (mois) {
		case 1:
			myMois = "Janvier";
			break;
		case 2:
			myMois = "Février";
			break;
		case 3:
			myMois = "Mars";
			break;
		case 4:
			myMois = "Avril";
			break;
		case 5:
			myMois = "Mai";
			break;
		case 6:
			myMois = "Juin";
			break;
		case 7:
			myMois = "Juillet";
			break;
		case 8:
			myMois = "Août";
			break;
		case 9:
			myMois = "Septembre";
			break;
		case 10:
			myMois = "Octobre";
			break;
		case 11:
			myMois = "Novembre";
			break;
		case 12:
			myMois = "Décembre";
			break;
		}
		return myMois;
	}

	public static int GetIntValueByBoolean(Boolean val) {
		int a = 0;
		if (val) {
			a = 1;
		}

		return a;
	}

	public static int GetInt(String pays) {
		return 0;
	}

	public static String FiltreCode(String codedebut, String codefin, String tableName, String champcode) {

		String sqlRequest = "";
		if (!codedebut.equals("")) {
			sqlRequest += " AND " + tableName + "." + champcode + ">='" + codedebut + "'";
		}

		if (!codefin.equals("")) {
			sqlRequest += " AND " + tableName + "." + champcode + "<='" + codefin + "'";
		}

		return sqlRequest;

	}

	public static String FiltreDate(Date datedebut, Date datefin, String tableName, String champcode) {

		String sqlRequest = "";

		if (datedebut != null) {
			sqlRequest += " AND " + tableName + "." + champcode + ">='" + convertDate(datedebut, false) + "'";
		}

		if (datefin != null) {
			sqlRequest += " AND " + tableName + "." + champcode + "<='" + convertDate(datefin, false) + " 23:59:59'";
		}

		return sqlRequest;

	}

	public static String FiltreDate(String datedebut, String datefin, String tableName, String champcode) {

		String sqlRequest = "";

		if (datedebut != null) {
			if (datedebut.trim() != "")
				sqlRequest += " AND " + tableName + "." + champcode + ">='" + datedebut + "'";
		}

		if (datefin != null) {
			if (datefin.trim() != "")
				sqlRequest += " AND " + tableName + "." + champcode + "<='" + datefin + "'";
		}

		return sqlRequest;

	}

	public static long daysBetween(java.util.Date datedebut, java.util.Date datefin) {

		long days = 0;

		long diff = datefin.getTime() - datedebut.getTime();
		days = diff / (1000 * 60 * 60 * 24);

		return days;
	}

	public static java.util.Date getDateAdded(java.util.Date datetomodify, int intadd, int positiontoadd) {

		Calendar ctest = Calendar.getInstance();
		ctest.setTime(datetomodify);
		switch (positiontoadd) {
		case 0:
			ctest.add(Calendar.DATE, intadd);
			break;
		case 1:
			ctest.add(Calendar.MONTH, intadd);
			break;
		case 2:
			ctest.add(Calendar.YEAR, intadd);
			break;
		}

		java.util.Date dateadded = (java.util.Date) ctest.getTime();

		return dateadded;
	}

	public static int getDataInDate(java.util.Date datedata, int position) {
		int t = 0;

		Calendar date = new GregorianCalendar();
		date.setTime(datedata);
		switch (position) {
		case 0:
			t = date.get(Calendar.DATE);
			break;
		case 1:
			t = date.get(Calendar.MONTH);
			break;
		case 2:
			t = date.get(Calendar.YEAR);
			break;
		}

		return t;
	}

	public static int getDaysinMoth(java.util.Date datedata) {

		int days = 0;
		Calendar datefin = new GregorianCalendar();
		datefin.setTime(datedata);
		Calendar c = Calendar.getInstance();
		c.set(Calendar.YEAR, datefin.get(Calendar.YEAR)); // on stocke l' AnnÃ©e
		c.set(Calendar.MONTH, datefin.get(Calendar.MONTH)); // on stocke le Mois
		days = c.getActualMaximum(Calendar.DATE);

		return days;

	}

	public static HttpSession getSession() {
		FacesContext cont = FacesContext.getCurrentInstance();
		return (HttpSession) cont.getExternalContext().getSession(true);

	}

	public static String completerCompte(String compte) {

		String _compte = "";
		if (compte == null || compte.trim().equals("")) {
			_compte = "0000000";
		} else if (compte.trim().length() == 1) {
			_compte = compte + "000000";
		} else if (compte.trim().length() == 2) {
			_compte = compte + "00000";
		} else if (compte.trim().length() == 3) {
			_compte = compte + "0000";
		} else if (compte.trim().length() == 4) {
			_compte = compte + "000";
		} else if (compte.trim().length() == 5) {
			_compte = compte + "00";
		} else if (compte.trim().length() == 6) {
			_compte = compte + "0";
		} else if (compte.trim().length() == 7) {
			_compte = compte;
		}

		return _compte;
	}

	public static String completerChrono(int chrono) {

		String _chrono = "";
		if (chrono < 10) {
			_chrono = "0000" + chrono;
		} else if (chrono < 100) {
			_chrono = "000" + chrono;
		} else if (chrono < 1000) {
			_chrono = "00" + chrono;
		} else if (chrono < 10000) {
			_chrono = "0" + chrono;
		} else
			_chrono = "" + chrono;

		return _chrono;
	}

	

	public static boolean verifierClefControle(String nif) {

		boolean valide = false;
		if (nif == null || nif.trim().length() != 8) {
			afficherMessage("Attention!!", "NIF Invalide");
		} else {
			String clef = "";
			int a1 = Integer.valueOf(nif.substring(0, 1)), a2 = Integer.valueOf(nif.substring(1, 2)),
					a3 = Integer.valueOf(nif.substring(2, 3)), a4 = Integer.valueOf(nif.substring(3, 4)),
					a5 = Integer.valueOf(nif.substring(4, 5)), a6 = Integer.valueOf(nif.substring(5, 6)),
					a7 = Integer.valueOf(nif.substring(6, 7)), b1 = a1 * 7, b2 = a2 * 8, b3 = a3 * 9, b4 = a4 * 10,
					b5 = a5 * 11, b6 = a6 * 12, b7 = a7 * 13;

			int somme = b1 + b2 + b3 + b4 + b5 + b6 + b7;
			int mod = somme % 24;
			switch (mod) {
			case 0:
				clef = "A";
				break;
			case 1:
				clef = "B";
				break;
			case 2:
				clef = "C";
				break;
			case 3:
				clef = "D";
				break;
			case 4:
				clef = "E";
				break;
			case 5:
				clef = "F";
				break;
			case 6:
				clef = "G";
				break;
			case 7:
				clef = "H";
				break;
			case 8:
				clef = "J";
				break;
			case 9:
				clef = "K";
				break;
			case 10:
				clef = "L";
				break;
			case 11:
				clef = "M";
				break;
			case 12:
				clef = "N";
				break;
			case 13:
				clef = "P";
				break;
			case 14:
				clef = "Q";
				break;
			case 15:
				clef = "R";
				break;
			case 16:
				clef = "S";
				break;
			case 17:
				clef = "T";
				break;
			case 18:
				clef = "U";
				break;
			case 19:
				clef = "V";
				break;
			case 20:
				clef = "W";
				break;
			case 21:
				clef = "X";
				break;
			case 22:
				clef = "Y";
				break;
			case 23:
				clef = "Z";
				break;
			default:
				break;
			}

			if (nif.substring(7, 8).trim().equals(clef.trim()))
				valide = true;
			else
				afficherMessage("Attention!!", "NIF Invalide");
		}

		return valide;
	}

	public static String nbreDecimalSansSeparateur(String nombre) {
		String valeur = "";
		if (nombre != null) {
			if (!nombre.trim().equals("")) {
				String tab[] = NbreDecimal(nombre, 3, false).split(",");
				valeur = tab[0] + "." + tab[1];
			}
		}
		return valeur;
	}

	public static String NbreDecimal(String Nombre, int NbrePositionsDecimales, Boolean SeparateurMilliers) {

		double mount = Double.parseDouble(Nombre);

		return decimalNumber(mount, NbrePositionsDecimales, SeparateurMilliers);
	}

	public static String decimalNumber(double nombre, int nbrDc, boolean separat) {

		DecimalFormat format = null;
		String nbr = "0";
		String fmt = "";
		if (nombre != 0) {
			if (nbrDc > 0) {
				fmt += ".0";
				for (int i = 1; i < nbrDc; i++) {
					fmt += "#";
				}
			}

			if (separat) {

				format = new DecimalFormat("###,###,###" + fmt);
				DecimalFormatSymbols s = format.getDecimalFormatSymbols();
				s.setGroupingSeparator(' ');
				format.setDecimalFormatSymbols(s);

			} else {
				format = new DecimalFormat("######" + fmt);
			}
			nbr = (format.format(nombre));
		}

		return nbr;
	}

	public static String NoSepartorNumber(String number) {
		String nb = "";
		String[] mots = null;
		String decimal = "";
		for (int k = 0; k < number.length() - 1; k++) {
			if (number.charAt(k) == ',') {
				mots = number.split(",");
				decimal = mots[1];

			}
		}

		DecimalFormat formater = new DecimalFormat("###,###,###,###,##0");
		try {
			nb = formater.parse(number).toString();
			if (decimal != "")
				nb += "." + mots[1];
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return nb;
	}

	public static String getdayOfWeek(Date dte) {
		Calendar c = Calendar.getInstance();
		c.setTime(dte);
		int dayOfWeek = c.get(Calendar.DAY_OF_WEEK) - 1;
		String jour = "";

		switch (dayOfWeek) {
		case 1:
			jour = "LUNDI";
			break;
		case 2:
			jour = "MARDI";
			break;
		case 3:
			jour = "MERCREDI";
			break;
		case 4:
			jour = "JEUDI";
			break;
		case 5:
			jour = "VENDREDI";
			break;
		case 6:
			jour = "SAMEDI";
			break;
		case 7:
			jour = "DIMANCHE";
			break;
		default:
			jour = "0";
			break;
		}
		return jour;
	}

	public static String changeDateFormate(Date dt) {

		SimpleDateFormat fmt = null;
		fmt = new SimpleDateFormat("dd/MM/yyyy");

		if (dt != null) {
			String myDate = fmt.format(dt);
			return myDate;
		} else
			return "";
	}

	public static String changeStringFormat(String dt) {
		String dte = "";

		String[] mot = dt.split("-");
		dte = mot[2] + "-" + mot[1] + "-" + mot[0];

		return dte;
	}

	public static long differenceDate(Date date1, Date date2) {
		long UNE_HEURE = 60 * 60 * 1000L;

		long diff = 0;

		if (date1 != null) {
			if (date2 != null)
				diff = ((date2.getTime() - date1.getTime() + UNE_HEURE) / (UNE_HEURE * 24));
		}

		return diff;
	}

	public static String moisEnLettres(int s) {
		String mois = "";
		switch (s) {
		case 1:
			mois = "Janvier";
			break;
		case 2:
			mois = "Février";
			break;
		case 3:
			mois = "Mars";
			break;
		case 4:
			mois = "Avril";
			break;
		case 5:
			mois = "Mais";
			break;
		case 6:
			mois = "Juin";
			break;
		case 7:
			mois = "Juillet";
			break;
		case 8:
			mois = "Août";
			break;
		case 9:
			mois = "Septembre";
			break;
		case 10:
			mois = "Octobre";
			break;
		case 11:
			mois = "Novembrer";
			break;
		case 12:
			mois = "Décembre";
			break;
		}
		return mois;
	}

	// Trésor Declarations

	public static Date addYear(java.util.Date date, int YearsNumber) {

		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.YEAR, Integer.valueOf(convertDate(date, true).split("-")[2]));
		cal.set(Calendar.MONTH, (Integer.valueOf(convertDate(date, true).split("-")[1])) - 1);
		cal.set(Calendar.DAY_OF_MONTH, Integer.valueOf(convertDate(date, true).split("-")[0]));
		cal.add(Calendar.YEAR, YearsNumber);

		return cal.getTime();

	}

	public static Date addMonth(java.util.Date date, int monthsNumber) {

		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.YEAR, Integer.valueOf(convertDate(date, true).split("-")[2]));
		cal.set(Calendar.MONTH, (Integer.valueOf(convertDate(date, true).split("-")[1])) - 1);
		cal.set(Calendar.DAY_OF_MONTH, Integer.valueOf(convertDate(date, true).split("-")[0]));

		cal.add(Calendar.MONTH, monthsNumber);

		return cal.getTime();
	}

	public static Date addDay(java.util.Date date, int daysNumber) {

		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.YEAR, Integer.valueOf(convertDate(date, true).split("-")[2]));
		cal.set(Calendar.MONTH, (Integer.valueOf(convertDate(date, true).split("-")[1])) - 1);
		cal.set(Calendar.DAY_OF_MONTH, Integer.valueOf(convertDate(date, true).split("-")[0]));
		cal.add(Calendar.DAY_OF_MONTH, daysNumber);

		return cal.getTime();
	}

	public static Date addDate(java.util.Date date, int daysNumber, int monthsNumber, int YearsNumber) {

		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.YEAR, Integer.valueOf(convertDate(date, true).split("-")[2]));
		cal.set(Calendar.MONTH, (Integer.valueOf(convertDate(date, true).split("-")[1])) - 1);
		cal.set(Calendar.DAY_OF_MONTH, Integer.valueOf(convertDate(date, true).split("-")[0]));

		cal.add(Calendar.DAY_OF_MONTH, daysNumber);
		cal.add(Calendar.DAY_OF_MONTH, daysNumber);
		cal.add(Calendar.MONTH, monthsNumber);

		return cal.getTime();
	}

	public static String convertDateWithHourMinutesSec(java.util.Date date, boolean formatfr) {
		SimpleDateFormat fmt = null;
		if (formatfr) {
			fmt = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		} else {
			fmt = new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss");
		}

		if (date != null) {
			String myDate = fmt.format(date);
			return myDate;
		} else
			return "";

	}

	public static double getElapsedTime(Date date1, Date date2) {
		double durationInDays = 0;
		double durationInSec = 0;
		if (date1 != null && date2 != null) {
			if (date2.after(date1))

				durationInSec = ((date2.getTime() - date1.getTime()) / 1000);
			durationInDays = durationInSec / 86400;

		}

		return durationInDays;
	}

	public static double arrondissementDouble(double a, int n) {
		double p = Math.pow(10.0, n);
		return Math.floor((a * p) + 0.5) / p;
	}

	public static double calculEcart(double dureePrevue, double dureeRealisee) {
		double ecart = 0;

		ecart = dureePrevue - dureeRealisee;

		return ecart;
	}

	public static double ecartPourcentage(double dureePrevue, double dureeRealisee) {
		double ecartPourc = 0;
		ecartPourc = (dureeRealisee * 100) / dureePrevue;

		return ecartPourc;
	}

	public static String GetBooleanValueByString(String val) {

		if (val.compareTo("true") == 0) {
			return "Oui";
		} else
			return "Non";

	}

	public static boolean GetBooleanValueByInt(int val) {
		boolean b = false;
		switch (val) {
		case 0:
			b = false;
			break;
		case 1:
			b = true;
			break;
		}
		return b;

	}

	public static String motCripte(String mot) {
		String crpt = "";
		String pos = "";
		for (int i = 0; i < mot.length(); i++) {
			pos = getPosition(String.valueOf(mot.charAt(i)));

			if (!pos.equals(" "))
				crpt += getPosition(String.valueOf(mot.charAt(i)));
			else
				crpt += "S" + String.valueOf(mot.charAt(i)) + "S ";

		}
		return crpt;
	}

	private static String getPosition(String s) {
		String value = " ";
		String size = "";
		String[][] tble = { { "A", "B", "C", "1", "D", "E" }, { "F", "2", "G", "H", "3", "I" },
				{ "J", "K", "4", "5", "L", "M" }, { "N", "O", "6", "7", "P", "Q" }, { "R", "8", "S", "T", "9", "U" },
				{ "V", "W", "X", "0", "Y", "Z" } };
		size = typeChar(s);
		for (int i = 0; i < tble.length; i++) {

			for (int j = 0; j < tble[i].length; j++) {
				if (s.toUpperCase().trim().equals(tble[i][j])) {
					value = i + size + j + " ";
					return value;
				}
			}
		}

		return value;
	}

	public static String decodeWord(String[] chaine) {
		String mot = "";
		int k = 0, j = 0;
		char typ = 0;

		for (int i = 0; i < chaine.length; i++) {
			if (chaine[i].length() > 2) {
				if (chaine[i].charAt(0) != 'S') {
					try {
						typ = chaine[i].charAt(1);
						k = Integer.valueOf(chaine[i].split(String.valueOf(typ))[0]);
						j = Integer.valueOf(chaine[i].split(String.valueOf(typ))[1]);

						if (j <= 5 && k <= 5) {
							if (typ == 'U')
								mot += getletter(k, j).toUpperCase();
							if (typ == 'L')
								mot += getletter(k, j).toLowerCase();
							if (typ == 'N')
								mot += getletter(k, j);
						} else
							return null;
					} catch (NumberFormatException e) {
						return null;
					}
				} else {
					typ = chaine[i].charAt(1);

					if (typ == 'E')
						mot += " ";
					else
						mot += chaine[i].charAt(1);
				}
			}
		}
		return mot;
	}

	private static String getletter(int i, int j) {
		String mot = "";
		String[][] tble = { { "A", "B", "C", "1", "D", "E" }, { "F", "2", "G", "H", "3", "I" },
				{ "J", "K", "4", "5", "L", "M" }, { "N", "O", "6", "7", "P", "Q" }, { "R", "8", "S", "T", "9", "U" },
				{ "V", "W", "X", "0", "Y", "Z" } };
		mot = tble[i][j];
		return mot;
	}

	private static String typeChar(String s) {
		String type = "";
		Pattern pU = Pattern.compile("[A-Z]");
		Pattern pL = Pattern.compile("[a-z]");
		Pattern pN = Pattern.compile("[0-9]");

		Matcher matcherU = pU.matcher(s);
		Matcher matcherL = pL.matcher(s);
		Matcher matcherN = pN.matcher(s);

		if (matcherU.find()) {
			type = "U";
		}
		if (matcherL.find()) {
			type = "L";
		}
		if (matcherN.find()) {
			type = "N";
		}
		if (s.equals(" "))
			type = "E";

		return type;
	}

	public static long getdifferenceJours(Date date1, Date date2) {
		long durationInDays = 0;
		long durationInSec = 0;
		if (date1 != null && date2 != null) {
			if (date2.after(date1))

				durationInSec = ((date2.getTime() - date1.getTime()) / 1000);
			durationInDays = durationInSec / 86400;

		}

		return durationInDays;
	}

	public static Date validerDate(String myDate) {
		Date dateValide = null;
		String[] tDate = myDate.split("/");
		try {
			int day = Integer.valueOf(tDate[0]), month = Integer.valueOf(tDate[1]), year = Integer.valueOf(tDate[2]);
			dateValide = toDate(year, month, day);
		} catch (Exception e) {
			dateValide = null;
		}

		return dateValide;
	}

	

	public static class TraitementMontant {

		private static String unites(int unite) {

			String unit = "";
			switch (unite) {

			case 0:
				unit = "zéro";
				break;
			case 1:
				unit = "un";
				break;
			case 2:
				unit = "deux";
				break;
			case 3:
				unit = "trois";
				break;
			case 4:
				unit = "quatre";
				break;
			case 5:
				unit = "cinq";
				break;
			case 6:
				unit = "six";
				break;
			case 7:
				unit = "sept";
				break;
			case 8:
				unit = "huit";
				break;
			case 9:
				unit = "neuf";
				break;
			case 10:
				unit = "dix";
				break;
			case 11:
				unit = "onze";
				break;
			case 12:
				unit = "douze";
				break;
			case 13:
				unit = "treize";
				break;
			case 14:
				unit = "quatorze";
				break;
			case 15:
				unit = "quinze";
				break;
			case 16:
				unit = "seize";
				break;
			case 17:
				unit = "dix-sept";
				break;
			case 18:
				unit = "dix-huit";
				break;
			case 19:
				unit = "dix-neuf";
				break;
			}
			return unit;

		}

		private static String dizaines(int dizaine) {

			String _dizaine = "";
			switch (dizaine) {
			case 2:
				_dizaine = "vingt";
				break;
			case 3:
				_dizaine = "trente";
				break;
			case 4:
				_dizaine = "quarante";
				break;
			case 5:
				_dizaine = "cinquante";
				break;
			case 6:
				_dizaine = "soixante";
				break;
			case 7:
				_dizaine = "soixante";
				break;
			case 8:
				_dizaine = "quatre-vingt";
				break;
			case 9:
				_dizaine = "quatre-vingt";
				break;

			}
			return _dizaine;

		}

		private static String getDizaines(double montant, boolean sup) {

			String _montant = "";
			if (montant < 20) {
				_montant = unites((int) montant);
			} else {
				int div = (int) (montant / 10);
				int mod = (int) (montant % 10);
				_montant = dizaines(div);

				if (div == 7 || div == 9) {
					int diz = 10 + mod;
					_montant += "-" + unites(diz);
				} else {
					if (mod == 0 && div == 8) {
						if (!sup)
							_montant += "s";
					} else if (mod == 1) {
						_montant += " et un";
					} else if (mod > 1) {
						_montant += "-" + unites(mod);
					}
				}
			}
			return _montant;
		}

		private static String getCentaines(double montant, boolean sup) {

			String _montant = "";
			int div = (int) (montant / 100);
			int mod = (int) (montant % 100);

			if (div == 1) {
				_montant = "cent";
			} else {
				_montant = unites(div) + " cent";
			}

			if (mod == 0) {
				if (div > 1 && !sup)
					_montant += "s";
			} else {
				_montant += " " + getDizaines(mod, sup);
			}

			return _montant;
		}

		private static String getMille(double montant) {

			String _montant = "";
			int div = (int) (montant / 1000);
			int mod = (int) (montant % 1000);

			if (div > 99)
				_montant = getCentaines(div, true) + " mille";
			else if (div > 1)
				_montant = getDizaines(div, true) + " mille";
			else if (div > 0)
				_montant = "mille";

			if (mod > 99)
				_montant += " " + getCentaines(mod, false);
			else if (mod > 0) {
				_montant += " " + getDizaines(mod, false);
			}

			return _montant;
		}

		private static String getMillion(double montant) {

			String _montant = "";
			int div = (int) (montant / 1000000);
			int mod = (int) (montant % 1000000);

			if (div > 99)
				_montant = getCentaines(div, false) + " millions";
			else if (div > 1)
				_montant = getDizaines(div, false) + " millions";
			else
				_montant = "un million";

			if (mod > 999)
				_montant += " " + getMille(mod);
			else if (mod > 99)
				_montant += " " + getCentaines(mod, false);
			else if (mod > 1)
				_montant += " " + getDizaines(mod, false);

			return _montant;
		}

		private static String getMilliard(double montant) {

			String _montant = "";
			int div = (int) (montant / 1000000000);
			int mod = (int) (montant % 1000000000);

			if (div > 99)
				_montant = getCentaines(div, false) + " milliards";
			else if (div > 1)
				_montant = getDizaines(div, false) + " milliards";
			else
				_montant = "un milliard";

			if (mod > 999999)
				_montant += " " + getMillion(mod);
			else if (mod > 999)
				_montant += " " + getMille(mod);
			else if (mod > 99)
				_montant += " " + getCentaines(mod, false);
			else if (mod > 1)
				_montant += " " + getDizaines(mod, false);

			return _montant;
		}

		public static String getMontantEnLettre(double montant) {

			String _montant = "";

			if (montant > 999999999999.0)
				_montant = "Ce montant ne peut pas être traité";
			else if (montant <= 999999999999.0 && montant > 999999999.0) {
				_montant = getMilliard(montant);
			} else if (montant <= 999999999.0 && montant > 999999.0) {
				_montant = getMillion(montant);
			} else if (montant <= 999999.0 && montant > 999.0) {
				_montant = getMille(montant);
			} else if (montant <= 999.0 && montant > 99) {
				_montant = getCentaines(montant, false);
			} else if (montant <= 99 && montant >= 0) {
				_montant = getDizaines(montant, false);
			} else {
				_montant = "Le montant négatif ne peut pas être traité";
			}

			return _montant;
		}

		public static String getMontantEnLettreDevise(double montant, int nbreCentime, String devise) {

			List<Double> montants = getValeurs(montant, nbreCentime);
			String _montant = "";

			if (montants.get(1) > 0) {
				_montant = getMontantEnLettre(montants.get(0)) + " " + devise + " "
						+ getMontantEnLettre(montants.get(1)) + " centimes";
			} else if (montants.get(1) == 0) {
				_montant = getMontantEnLettre(montants.get(0)) + " " + devise;
			}

			return _montant;
		}

		private static List<Double> getValeurs(double somme, int nbreDecimal) {

			long _somme = new Double((somme * 1000)).longValue();
			somme = Double.valueOf(_somme) / 1000;

			List<Double> sommes = new ArrayList<Double>();
			long e = new Double(somme).longValue();
			sommes.add(Double.valueOf(e));
			if (nbreDecimal > 0) {
				// on crée un DecimalFormat pour formater le double en chaine :
				DecimalFormat df = new DecimalFormat();
				df.setGroupingUsed(false); // Pas de regroupement dans la partie
											// entière
				df.setMaximumFractionDigits(nbreDecimal); // Au maximum 340
															// décimales (valeur
															// max. pour les
															// doubles / voir la
															// doc)
				// On formate le double en chaine
				String str = df.format(somme);
				// On récupère le caractère séparateur entre la partie entière
				// et décimale :
				char separator = df.getDecimalFormatSymbols().getDecimalSeparator();
				// On ne récupère que la partie décimale :
				str = str.substring(str.indexOf(separator) + 1);
				// Que l'on transforme en double :
				if (str.trim().length() == 1) {
					str += "0";
				}

				double dec = Double.parseDouble(str);
				if (dec == Double.valueOf(somme))
					dec = 0;
				sommes.add(dec);
			} else {
				sommes.add(0.0);
			}
			return sommes;
		}

		public static String getMontantFormate(double montant, int nbrCentime) {

			String montantString = "";
			List<Double> montants = getValeurs(montant, nbrCentime);
			if (montant > 0) {
				if (montants.get(0) == 0) {
					if (nbrCentime > 0)
						montantString = "0." + decimalNumber(montants.get(1), 0, true);
					else
						montantString = decimalNumber(montant, 0, true);
				} else {
					if (nbrCentime > 0) {
						if (montants.get(1) == 0)
							montantString = decimalNumber(montant, 0, true);
						else
							montantString = decimalNumber(montant, nbrCentime, true);
					} else if (nbrCentime == 0) {
						montantString = decimalNumber(montant, nbrCentime, true);
					}
				}
				String[] m = montantString.trim().split(",");
				double _dec = 0;
				try {
					_dec = Double.valueOf(m[1].trim());
				} catch (Exception e) {
					//
				}
				if (_dec > 0) {
					switch (nbrCentime) {
					case 2:
						if (m[1].trim().length() == 1) {
							montantString += "0";
						}
						break;
					case 3:
						if (m[1].trim().length() == 1) {
							montantString += "00";
						} else if (m[1].trim().length() == 2) {
							montantString += "0";
						}
						break;
					case 4:
						if (m[1].trim().length() == 1) {
							montantString += "000";
						} else if (m[1].trim().length() == 2) {
							montantString += "00";
						} else if (m[1].trim().length() == 3) {
							montantString += "0";
						}
						break;
					}
				}

			} else {
				montantString = "0";
			}

			return montantString;
		}
	}

	public static String[] changeDoubleInString(String mntStrng) {
		double mnt = 0.0;
		String mntRetuned[] = new String[2];
		try {
			mnt = Double.valueOf(mntStrng.replace(" ", "").replace(",", "."));
			mntRetuned[0] = "" + mnt;
		} catch (Exception e) {
			mnt = 0.0;
			mntRetuned[0] = "0";
		} finally {
			if (mnt < 0)
				mntRetuned[0] = "0";
			if (mnt > 0) {
				mntRetuned[1] = Helper.TraitementMontant.getMontantFormate(mnt, 0);
				mntRetuned[0] = "" + Double.valueOf(mntRetuned[1].replace(" ", "").replace(",", ".").trim());
			} else {
				mntRetuned[0] = "0";
				mntRetuned[1] = "";
			}
		}
		return mntRetuned;
	}

	public static String[] changeIntInString(String nombreStrng) {
		int nombre = 0;
		String mntRetuned[] = new String[2];
		try {
			nombre = Integer.parseInt(nombreStrng.replace(" ", "").replace(",", "."));
			mntRetuned[0] = "" + nombre;
		} catch (Exception e) {
			nombre = 0;
			mntRetuned[0] = "0";
		} finally {
			if (nombre < 0)
				mntRetuned[0] = "0";

			if (nombre > 0) {
				mntRetuned[1] = Helper.TraitementMontant.getMontantFormate(nombre, 0);
				mntRetuned[0] = "" + Integer.parseInt(mntRetuned[1].replace(" ", "").replace(",", ".").trim());
			} else {
				mntRetuned[0] = "0";
				mntRetuned[1] = "";
			}
		}
		return mntRetuned;
	}

	public static String FormterNombre(String txt, int length) {
		String p = String.valueOf(length);
		if (txt.trim().equals(""))
			txt = "00000000";
		else {
			if (txt.trim().length() < length)
				txt = String.format("%" + p + "s", txt.trim()).replace(' ', '0');
		}
		return txt;
	}

	public static void afficherMessage(String titre, String message) {
		FacesMessage msg = new FacesMessage(titre, message);
		FacesContext.getCurrentInstance().addMessage(null, msg);
	}

	public static String getExtension(FileUploadEvent file) {
		String extension = "";
		try {
			if (file != null) {

				if (file.getFile().getFileName().contains(".docx"))
					extension = ".docx";
				else if (file.getFile().getFileName().contains(".doc"))
					extension = ".doc";
				else if (file.getFile().getFileName().contains(".xlsx"))
					extension = ".xlsx";
				else if (file.getFile().getFileName().contains(".xls"))
					extension = ".xls";
				else if (file.getFile().getFileName().contains(".csv"))
					extension = ".csv";
				else if (file.getFile().getFileName().contains(".jpg"))
					extension = ".jpg";
				else if (file.getFile().getFileName().contains(".gif"))
					extension = ".gif";
				else if (file.getFile().getFileName().contains(".png"))
					extension = ".png";
				else if (file.getFile().getFileName().contains(".jpeg"))
					extension = ".jpeg";
				else if (file.getFile().getFileName().contains(".pdf"))
					extension = ".pdf";
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return extension;
	}

	public static void creerRepertoire(String nom) {

		try {
			ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
					.getContext();
			String url = servletContext.getRealPath("/resources") + "\\" + nom;
			File directory = new File(url);

			if (!directory.exists()) {
				directory.mkdir();
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static String creerFichier(FileUploadEvent event, String repertoire, String nomFichier) {
		String url = "";
		try {
			InputStream in = event.getFile().getInputstream();
			ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
					.getContext();
			url = servletContext.getRealPath("/resources") + "\\" + repertoire + "\\" + nomFichier;

			OutputStream out = new FileOutputStream(new File(url));
			int read = 0;
			byte[] bytes = new byte[1024];
			while ((read = in.read(bytes)) != -1) {
				out.write(bytes, 0, read);
			}
			in.close();
			out.flush();
			out.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return url;
	}

	public static String getURL(String repertoire, String nomFichier) {
		String url = "";
		try {
			ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
					.getContext();
			url = servletContext.getRealPath("/resources") + "\\" + repertoire + "\\" + nomFichier;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return url;
	}

	public static int getYearFromDate(java.util.Date date) {
		Calendar cal = GregorianCalendar.getInstance();
		cal.setTime(date);
		return cal.get(GregorianCalendar.YEAR);
	}

	// public static Cell getCellule(String label_cellule,Font format,int
	// alignement_vertical,int alignement_horizontal,int bordure,int
	// cellules_fusionnees){
	//
	// Cell colonne=null;
	// Paragraph para = new Paragraph(label_cellule,format);
	//
	// try {
	// colonne= new Cell(para);
	// colonne.setHeader(true);
	// colonne.setVerticalAlignment(alignement_vertical);
	// colonne.setHorizontalAlignment(alignement_horizontal);
	// if(bordure==0||bordure==1)
	// colonne.setBorder(bordure);
	// colonne.setColspan(cellules_fusionnees);
	//
	// } catch (BadElementException e) {
	//
	// e.printStackTrace();
	// }
	//
	// return colonne;
	//
	// }
	//
	// public static Cell getCellule(String label_cellule,Font format,int
	// alignement_vertical,int alignement_horizontal,int bordure,int
	// cellules_fusionnees,Color couleur){
	//
	// Cell colonne=null;
	// Paragraph para = new Paragraph(label_cellule,format);
	//
	// try {
	// colonne= new Cell(para);
	// colonne.setHeader(true);
	// colonne.setVerticalAlignment(alignement_vertical);
	// colonne.setHorizontalAlignment(alignement_horizontal);
	// if(bordure==0||bordure==1)
	// colonne.setBorder(bordure);
	// else if(bordure==12)//pour les lignes droite
	// colonne.setBorder(bordure);
	//
	// colonne.setColspan(cellules_fusionnees);
	// colonne.setBackgroundColor(couleur);
	//
	// } catch (BadElementException e) {
	// System.out.println("Dans getCellule: "+e.getMessage());
	// }
	//
	// return colonne;
	// }
	//
	public static int nbOfMonthsBetweenTwoDates(String dateString1, String dateString2) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Date date1 = sdf.parse(dateString1);
		GregorianCalendar gc1 = new GregorianCalendar();
		gc1.setTime(date1);
		Date date2 = sdf.parse(dateString2);
		GregorianCalendar gc2 = new GregorianCalendar();
		gc2.setTime(date2);
		int gap = 0;
		gc1.add(GregorianCalendar.MONTH, 1);
		while (gc1.compareTo(gc2) <= 0) {
			gap++;
			gc1.add(GregorianCalendar.MONTH, 1);
		}
		return gap;
	}

	// =================================================@Méthode pour fermer les
	// pages=================================================
	public static void closePage() {
		try {
			FacesContext.getCurrentInstance().getExternalContext().redirect("/RestoBar/template.jsf");
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

	public static void afficherMessage(String titre, String message, FacesMessage.Severity severity) {
		FacesMessage msg = new FacesMessage(severity, titre, message);
		FacesContext.getCurrentInstance().addMessage(null, msg);
	}

	public static Object getSessionUser() {
		Object sessionUser = new Object();
		sessionUser = getSession().getAttribute("sessionUser");
		return sessionUser;

	}

	public static PrintService getSpecificPrintService(String name) {
		PrintService[] allPrinters = getAllPrinter();
		PrintService specificPrinter = null;
		for (int i = 0; i < allPrinters.length; i++) {
			if (allPrinters[i].getName().equals(name))
				specificPrinter = allPrinters[i];
		}
		return specificPrinter;
	}

	public static PrintService[] getAllPrinter() {
		PrintService[] allPrinters = PrintServiceLookup.lookupPrintServices(null, null);
		// for (int i = 0; i < allPrinters.length; i++)
		// System.out.println("le nom est : " + allPrinters[i].getName());

		return allPrinters;
	}

}
