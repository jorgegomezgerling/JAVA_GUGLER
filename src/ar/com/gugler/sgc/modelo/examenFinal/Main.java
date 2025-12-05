package ar.com.gugler.sgc.modelo.examenFinal;

import java.util.Date;

public class Main {

	public static void main(String[] args) {
		
		Profesor profesor = new Profesor();

		profesor.setNombres("Jorge");
		profesor.setApellido("Gomez Gerling");
		profesor.setCuil("2332342432349");
		
		profesor.mostrarInformacion();
	}

}
