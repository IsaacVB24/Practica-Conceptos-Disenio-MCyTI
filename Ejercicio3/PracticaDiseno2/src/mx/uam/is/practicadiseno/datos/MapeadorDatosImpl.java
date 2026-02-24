package mx.uam.is.practicadiseno.datos;

import java.util.ArrayList;
import java.util.List;

public class MapeadorDatosImpl implements MapeadorDatos {
	private final List <String> datos = new ArrayList<>();

    public MapeadorDatosImpl() {
		datos.add("Entrada 1");
		datos.add("Entrada 2");
		datos.add("Entrada 3");
    }
    /**
	 * Agrega un dato
	 *
	 * @param dato
	 * @return
	 */
    @Override
	public boolean agrega(String dato) {
		if(!dato.equals("") && !datos.contains(dato)) {
			datos.add(dato);
			return true;
		}
		return false;
    }

	/**
	 * Borra un dato
	 *
	 * @param dato
	 * @return
	 */
    @Override
	public boolean borra(String dato) {
		return datos.remove(dato);
    }

	/**
	 * Recupera un dato
	 *
	 * @return
	 */
    @Override
	public String[] dameDatos() {
		// Convierte la lista a un arreglo de cadenas y lo regresa
		String arregloDatos [] = new String[datos.size()];
		datos.toArray(arregloDatos);
		return arregloDatos;
    }

	/**
	 * Checa si un dato esta presente
	 *
	 * @param dato
	 * @return
	 */
    @Override
	public boolean contiene(String dato) {
        return datos.contains(dato);
    }
}
