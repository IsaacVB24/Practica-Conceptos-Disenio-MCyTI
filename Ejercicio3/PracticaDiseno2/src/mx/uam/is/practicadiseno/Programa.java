package mx.uam.is.practicadiseno;

import mx.uam.is.practicadiseno.datos.MapeadorDatosImpl;
import mx.uam.is.practicadiseno.negocio.ManejadorImpl;
import mx.uam.is.practicadiseno.vista.Ventana;

public class Programa {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		// Crea el mapedor de datos
		MapeadorDatosImpl mapeador = new MapeadorDatosImpl();

		// Crea el manejador

		ManejadorImpl manejador = new ManejadorImpl(mapeador);
		//ManejadorImpl manejador = new ManejadorImpl();

		// Crea la ventana y le pasa referencia
		Ventana ventana1 = new Ventana(manejador);
		Ventana ventana2 = new Ventana(manejador);
		Ventana ventana3 = new Ventana(manejador);

		// Asigna un título a cada ventana
		ventana1.setTitle("Ventana 1");
		ventana2.setTitle("Ventana 2");
		ventana3.setTitle("Ventana 3");

		manejador.agregaObservador(ventana1);
		manejador.agregaObservador(ventana2);
		manejador.agregaObservador(ventana3);

		// Muestra las ventanas asignándoles una posición en la pantalla (X, Y)
		ventana1.setLocation(100, 100); 
		ventana1.setVisible(true);
		
		ventana2.setLocation(550, 100); // 450 pixeles a la derecha
		ventana2.setVisible(true);
		
		ventana3.setLocation(1000, 100); // Más a la derecha
		ventana3.setVisible(true);
	}
}
