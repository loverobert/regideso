package com.managedBean;

public class Constante {

	public enum TypeMesure {
		ARRIVEE, DEPART, SERVICEAUX;
	}

	public static int getMesure(TypeMesure mesure) {

		int i = -1;
		switch (mesure) {
		case DEPART:
			i = 1;
			return i;
		case ARRIVEE:
			i = 2;
			return i;
		case SERVICEAUX:
			i = 3;
			return i;
		default:
			return -1;
		}
	}
}
