package tpfinal;

import java.sql.Date;
import java.time.LocalDate;

public final class UrbanizacionPlanificada extends Barrio {
	
	private String leyLegislatura;     
	private boolean conexionAguaPotable;
	
	
	
	public UrbanizacionPlanificada(String nombre, float superficieHectarea, String leyLegislatura, boolean conexionAguaPotable , Date fechaFundacion) {
		super(nombre, superficieHectarea, fechaFundacion);
		this.conexionAguaPotable = conexionAguaPotable;
		this.leyLegislatura = leyLegislatura;
	}

	public boolean tieneCriticidad() {
		if(conexionAguaPotable == false) {
			return true;
		}else {
			return false;
		}
	}
	
	public float calcularDensidad() {
		float densidad = getCantPersonas().size() / getSuperficieHectarea();
		
		return densidad;
	}

	public String getLeyLegislatura() {
		return leyLegislatura;
	}

	public void setLeyLegislatura(String leyLegislatura) {
		this.leyLegislatura = leyLegislatura;
	}

	public boolean getConexionAguaPotable() {
		return conexionAguaPotable;
	}

	public void setConexionAguaPotable(boolean conexionAguaPotable) {
		this.conexionAguaPotable = conexionAguaPotable;
	}
	
}
