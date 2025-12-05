package ar.com.gugler.sgc.modelo.examenFinal;

public class Alumno extends Persona {
	
	private String legajo;

	@Override
	public void mostrarInformacion() {
		// TODO Auto-generated method stub
		
	}

	public Alumno() {
		super();
	}

	public Alumno(String legajo) {
		super();
		this.legajo = legajo;
	}

	public String getLegajo() {
		return legajo;
	}

	public void setLegajo(String legajo) {
		this.legajo = legajo;
	}
	

}
