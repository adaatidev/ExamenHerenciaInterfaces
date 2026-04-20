package mandos;

/**
 * Subclase MandoMinicadena que hereda de Mando e implementa la interfaz
 * ModificarVolumen
 */
public class MandoMinicadena extends Mando implements ModificarVolumen {

	// Variables propias de esta clase
	private final int CANTIDAD = 10;
	private int volumen;

	// Constructor con parámetros
	public MandoMinicadena(int modelo, double precio) {
		super(modelo, precio);
	}

	/**
	 * Método subirVolumen implementado de la interfaz ModificarVolumen que
	 * comprueba que esté encendido para cambiar el volumen, si no, lanza una
	 * excepción
	 */
	@Override
	public void subirVolumen() throws MandoApagadoException {
		if (!isEncendido()) {
			throw new MandoApagadoException();
		}
		this.volumen = Math.min(100, volumen + CANTIDAD);
	}

	/**
	 * Método bajarVolumen implementado de la interfaz ModificalVolumen que
	 * comprueba que esté encendido para cambiar el volumen, si no, lanza una
	 * excepción
	 */
	@Override
	public void bajarVolumen() throws MandoApagadoException {
		if (!isEncendido()) {
			throw new MandoApagadoException();
		}
		this.volumen = Math.max(0, volumen - CANTIDAD);
	}

	/**
	 * Método toString heredado de Mando que imprime los datos del mando
	 */
	@Override
	public String toString() {
		return "[MANDO MINICADENA] Modelo: " + this.getModelo() + " | Precio: " + this.getPrecio() + " | Volumen: "
				+ volumen;
	}

}
