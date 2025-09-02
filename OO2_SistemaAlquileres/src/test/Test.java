package test;

import datos.Alquiler;
import datos.Propiedad;
import negocio.AlquilerAbm;
import negocio.PropiedadAbm;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Test 1:");
		System.out.println(PropiedadAbm.getInstancia().traer());

		System.out.println("Test 2:");

		System.out.println(AlquilerAbm.getInstancia().traerAlquiler(1));

		System.out.println("Test 3:");
		System.out.println(PropiedadAbm.getInstancia().traer(true));

		System.out.println("Test 4:");
		Alquiler alquier1 = AlquilerAbm.getInstancia().traerAlquiler(1);
		Propiedad p = alquier1.getPropiedad();
		System.out.println("Precio del alquiler con id: " + alquier1.getIdAlquiler() + ", es de: $"
				+ p.calcularPrecioFinal(alquier1));

		System.out.println("Test 5:");

	}

}
