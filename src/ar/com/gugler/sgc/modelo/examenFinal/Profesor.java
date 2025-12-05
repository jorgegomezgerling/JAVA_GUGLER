package ar.com.gugler.sgc.modelo.examenFinal;

import java.util.Date;

public class Profesor extends Persona {
	
	private String cuil;
	private Date fechaIngreso;
	
	public String getCuil() {
		return cuil;
	}
	public void setCuil(String cuil) {
		this.cuil = cuil;
	}
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	
	@Override
	public void mostrarInformacion() {
		String informacion = this.getNombres().toUpperCase() +" "+ this.getApellido().toUpperCase() +" "+  this.getCuil();
		System.out.println(informacion);
		}
	
	public Profesor(String cuil, Date fechaIngreso) {
		super();
		this.cuil = cuil;
		this.fechaIngreso = fechaIngreso;
	}
	
	public Profesor() {
		super();
	}
}
