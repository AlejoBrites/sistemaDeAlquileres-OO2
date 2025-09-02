package dao;

import java.util.ArrayList;
import java.util.List;

import datos.Propiedad;

public class PropiedadDao extends Dao<Propiedad> {
	private static PropiedadDao instancia = null;

	protected PropiedadDao() {

	}

	public static PropiedadDao getInstancia() {
		if (instancia == null) {
			instancia = new PropiedadDao();
		}
		return instancia;
	}

	public List<Propiedad> traer() {
		List<Propiedad> lista = new ArrayList<Propiedad>();

		try {
			iniciaOperacion();
			String hql = "from Propiedad p";
			lista = session.createQuery(hql, Propiedad.class).list();
		} finally {
			// TODO: handle finally clause
			session.close();
		}
		return lista;
	}

	public List<Propiedad> traerPropiedad(boolean tieneAscensor) {
		List<Propiedad> lista = new ArrayList<Propiedad>();

		try {
			iniciaOperacion();
			String hql = "from Departamento d where d.tieneAscensor=:tieneAscensor";
			lista = session.createQuery(hql, Propiedad.class).setParameter("tieneAscensor", tieneAscensor).list();
		} finally {
			// TODO: handle finally clause
			session.close();
		}
		return lista;
	}

}
