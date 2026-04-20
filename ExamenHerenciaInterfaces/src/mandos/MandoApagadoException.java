package mandos;

/**
 * Clase para emitir una excepción si un mando está apagado
 */
public class MandoApagadoException extends Exception {
	private static final long serialVersionUID = 1L;

	@Override
	public String toString() {
		return "ERROR: el mando está apagado.";
	}

}
