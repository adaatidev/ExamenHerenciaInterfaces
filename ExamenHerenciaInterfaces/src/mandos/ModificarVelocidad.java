package mandos;

/**
 * Interfaz para modificar la velocidad
 */
public interface ModificarVelocidad {

	/**
	 * Método para subir la la velocidad de aspiradora y aire acondicionado, si el
	 * mando está apagado lanza la excepción
	 * 
	 * @throws DispositivoApagadoException
	 */
	void subirVelocidad() throws MandoApagadoException;

	/**
	 * Método para bajar la velocidad de aspiradora y aire acondicionado, si el
	 * mando está apagado lanza la excepción
	 * 
	 * @throws DispositivoApagadoException
	 */
	void bajarVelocidad() throws MandoApagadoException;

}
