package mandos;

/**
 * Interfaz para modificar el volumen
 */
public interface ModificarVolumen {

	/**
	 * Método para subir el volumen de TV y minicadena, si el mando está apagado
	 * lanza la excepción
	 * 
	 * @throws DispositivoApagadoException
	 */
	void subirVolumen() throws MandoApagadoException;

	/**
	 * Método para bajar el volumen de TV y minicadena, si el mando está apagado
	 * lanza la excepción
	 * 
	 * @throws DispositivoApagadoException
	 */
	void bajarVolumen() throws MandoApagadoException;

}
