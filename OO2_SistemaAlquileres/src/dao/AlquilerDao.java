package dao;

import org.hibernate.Hibernate;

import datos.Alquiler;

public class AlquilerDao extends Dao<Alquiler> {
	private static AlquilerDao instancia = null;

	protected AlquilerDao() {

	}

	public static AlquilerDao getInstancia() {
		if (instancia == null) {
			instancia = new AlquilerDao();
		}
		return instancia;
	}

	public Alquiler traerAlquiler(int id) {
		Alquiler alquiler = null;

		try {
			iniciaOperacion();
			String hql = "from Alquiler a where a.id=:id";
			alquiler = (Alquiler) session.createQuery(hql).setParameter("id", id).uniqueResult();
			Hibernate.initialize(alquiler.getPropiedad());
		} finally {
			// TODO: handle finally clause
			session.close();
		}
		return alquiler;
	}

}
