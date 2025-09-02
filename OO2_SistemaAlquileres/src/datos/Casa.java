package datos;

public class Casa extends Propiedad {
	private boolean tienePatio;

	public Casa(double precioBase, String direccion, boolean tienePatio) {
		super(precioBase, direccion);
		this.tienePatio = tienePatio;
	}

	public Casa() {
		super();
	}

	@Override
	public double precioPorNoche() {
		double res = 0;
		if (tienePatio = true) {
			res = precioBase * 1.10;
		} else {
			res = precioBase;
		}

		return res;
	}

	public boolean isTienePatio() {
		return tienePatio;
	}

	public void setTienePatio(boolean tienePatio) {
		this.tienePatio = tienePatio;
	}

	@Override
	public String toString() {
		return "Casa [" + super.toString() + "tienePatio=" + tienePatio + "]\n";
	}
}
