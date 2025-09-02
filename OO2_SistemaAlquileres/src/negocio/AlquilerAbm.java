package negocio;

import dao.AlquilerDao;
import datos.Alquiler;

public class AlquilerAbm {
	private static AlquilerAbm instancia = null;

	protected AlquilerAbm() {

	}

	public static AlquilerAbm getInstancia() {
		if (instancia == null) {
			instancia = new AlquilerAbm();
		}
		return instancia;
	}

	public Alquiler traerAlquiler(int id) {
		return AlquilerDao.getInstancia().traerAlquiler(id);
	}

}
