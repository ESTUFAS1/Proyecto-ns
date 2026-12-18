package tpfinal;

import java.sql.Date;
import java.util.ArrayList;

public abstract class Barrio {
	private String nombre; 
	private float superficieHectarea;
	private Date fechaFundacion;
	private ArrayList<Persona> cantPersonas;
    
	
	public Barrio(String nombre,float superficieHectarea, Date fechaFundacion) {
		this.nombre = nombre;
		this.superficieHectarea = superficieHectarea;
		this.fechaFundacion=fechaFundacion;
	}
	
	public abstract boolean tieneCriticidad();
	
	public abstract float calcularDensidad();
	
	
//___________________________________________________________________________________	
	public Date getFechaFundacion() {
		return fechaFundacion;
	}
	
	public void setFechaFundacion(Date fechaFundacion) {
		this.fechaFundacion=fechaFundacion;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public float getSuperficieHectarea() {
		return superficieHectarea;
	}

	public void setSuperficieHectarea(float superficieHectarea) {
		this.superficieHectarea = superficieHectarea;
	}

	public ArrayList<Persona> getCantPersonas() {
		return cantPersonas;
	}

	public void setCantPersonas(ArrayList<Persona> cantPersonas) {
		this.cantPersonas = cantPersonas;
	}
}
