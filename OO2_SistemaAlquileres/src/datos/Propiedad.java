package datos;

public abstract class Propiedad {
	protected int idPropiedad;
	protected double precioBase;
	protected String direccion;

	public Propiedad(double precioBase, String direccion) {
		super();
		this.precioBase = precioBase;
		this.direccion = direccion;
	}

	public Propiedad() {
		super();
	}

	public abstract double precioPorNoche();

	public double calcularPrecioFinal(Alquiler alquiler) {

		return alquiler.precioFinal() + precioPorNoche();
	}

	public int getIdPropiedad() {
		return idPropiedad;
	}

	public void setIdPropiedad(int idPropiedad) {
		this.idPropiedad = idPropiedad;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	@Override
	public String toString() {
		return "Propiedad [idPropiedad=" + idPropiedad + ", precioBase=" + precioBase + ", direccion=" + direccion
				+ "]";
	}

}
