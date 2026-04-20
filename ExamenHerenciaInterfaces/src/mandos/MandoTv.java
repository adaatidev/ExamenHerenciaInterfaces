package mandos;

/**
 * Subclase MandoTv que hereda de Mando e implementa la interfaz
 * ModificarVolumen
 */
public class MandoTv extends Mando implements ModificarVolumen {

	// Variables propias de esta clase
	private final int CANTIDAD = 5;
	private int volumen = 10;
	private int canal = 8;

	// Constructor con parámetros
	public MandoTv(int modelo, double precio) {
		super(modelo, precio);
	}

	/**
	 * Método para cambiar el canal de la tv
	 * 
	 * @param canal introducido por el usuario
	 */
	public void cambiarCanal(int canal) {
		this.canal = canal;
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
		return "[MANDO TV] Modelo: " + this.getModelo() + " | Precio: " + this.getPrecio() + " | Volumen: " + volumen
				+ " | Canal: " + canal;
	}

}
