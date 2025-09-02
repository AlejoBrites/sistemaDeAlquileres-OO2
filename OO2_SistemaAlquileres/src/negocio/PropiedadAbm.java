package negocio;

import java.util.List;

import dao.PropiedadDao;
import datos.Propiedad;

public class PropiedadAbm {
	private static PropiedadAbm instancia = null;

	protected PropiedadAbm() {

	}

	public static PropiedadAbm getInstancia() {
		if (instancia == null) {
			instancia = new PropiedadAbm();
		}
		return instancia;
	}

	public List<Propiedad> traer() {
		return PropiedadDao.getInstancia().traer();
	}

	public List<Propiedad> traer(boolean tieneAscensor) {
		return PropiedadDao.getInstancia().traerPropiedad(tieneAscensor);
	}

}
