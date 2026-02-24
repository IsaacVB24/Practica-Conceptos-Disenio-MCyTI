package mx.uam.is.practicadiseno.negocio;

import java.util.ArrayList;
import java.util.List;

import mx.uam.is.practicadiseno.datos.MapeadorDatos;

public class ManejadorImpl implements Manejador {
	private final MapeadorDatos mapeador;
	private final List<Observador> observadores = new ArrayList<>();

	/**
	 * Constructor que inicializa con algunos datos
	 *
	 */
	public ManejadorImpl(MapeadorDatos mapeador) {
		this.mapeador = mapeador;
	}

	/**
	 * Recupera los datos
	 *
	 * @return la lista de datos
	 */
    @Override
	public String[] dameDatos() {
		return mapeador.dameDatos();
	}

	/**
	 * Agrega un dato mientras no este vacio y no este ya en la lista
	 *
	 * @param dato el dato a agregar
	 * @return true si se agrego exitosamente false sino
	 */
    @Override
	public boolean agrega(String dato) {
		if(mapeador.agrega(dato)) {
			notifica();
			return true;
		}
		return false;
	}

	/**
	 * Borra un dato de la list
	 *
	 * @param dato el dato a borrar
	 * @return true si se borro exitosamente, false sino
	 */
    @Override
	public boolean borra(String dato) {
		if(mapeador.borra(dato)) {
			notifica();
			return true;
		}
		return false;
	}

	/**
	 * Metodo llamado cuando se cierra la ventana
	 *
	 */
    @Override
	public void finaliza() {
		System.exit(0);
	}

	/**
	 * Agrega un observador
	 * @param o
	 * @return
	 */
	@Override
	public boolean agregaObservador(Observador o) {
		return observadores.add(o);
	}

	/**
	 * Quita un observador
	 * @param o
	 * @return
	 */
	@Override
	public boolean quitaObservador(Observador o) {
		return observadores.remove(o);
	}

	/**
	 * Notifica a los observadores de un cambio de estado
	 */
	private void notifica() {
		for(Observador o : observadores) {
			o.actualiza();
		}
	}
}
