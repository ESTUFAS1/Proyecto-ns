package tpfinal;

import java.sql.Date;
import java.time.LocalDate;

public final class TrazadoFormal extends Barrio{
	
	private int cantEdificios;
	private int porcetajeAsfalto;
	
	
	public TrazadoFormal(String nombre, float superficieHectarea,int cantEdificios, int porcentajeAsfalto, Date fechaFundacion) {
		super(nombre, superficieHectarea, fechaFundacion);
		this.porcetajeAsfalto = porcetajeAsfalto;
		this.cantEdificios = cantEdificios;
	}
	public boolean tieneCriticidad() {
		if(porcetajeAsfalto < 95) {
			return true;
		}else {
			return false;
		}
	}
	@Override
	public float calcularDensidad() {
		float densidad = (float)getCantPersonas().size() / cantEdificios;
		return densidad;
	}

	public int getCantEdificios() {
		return cantEdificios;
	}

	public void setCantEdificios(int cantEdificios) {
		this.cantEdificios = cantEdificios;
	}

	public int getPorcetajeAsfalto() {
		return porcetajeAsfalto;
	}

	public void setPorcetajeAsfalto(int porcetajeAsfalto) {
		this.porcetajeAsfalto = porcetajeAsfalto;
	}

}
