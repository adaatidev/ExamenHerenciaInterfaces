package mandos;

/**
 * Subclase MandoAspiradora que hereda de Mando e implementa la interfaz
 * ModificarVelocidad
 */
public class MandoAspiradora extends Mando implements ModificarVelocidad {

	// Variables propias de esta clase
	private int velocidad;

	// Constructor con parámetros
	public MandoAspiradora(int modelo, double precio) {
		super(modelo, precio);
		this.velocidad = 0;
	}

	/**
	 * Método subirVelocidad implementado de la interfaz ModificarVelocidad que
	 * comprueba que esté encendido para cambiar la velocidad, si no, lanza una
	 * excepción
	 */
	@Override
	public void subirVelocidad() throws MandoApagadoException {
		if (!isEncendido()) {
			throw new MandoApagadoException();
		}
		this.velocidad = Math.min(3, velocidad++);
	}

	/**
	 * Método bajarVelocidad implementado de la interfaz ModificarVelocidad que
	 * comprueba que esté encendido para cambiar la velocidad, si no, lanza una
	 * excepción
	 */
	@Override
	public void bajarVelocidad() throws MandoApagadoException {
		if (!isEncendido()) {
			throw new MandoApagadoException();
		}
		this.velocidad = Math.max(0, velocidad--);
	}

	/**
	 * Método toString heredado de Mando que imprime los datos del mando
	 */
	@Override
	public String toString() {
		return "[MANDO ASPIRADORA] Modelo: " + this.getModelo() + " | Precio: " + this.getPrecio() + " | Velocidad: "
				+ velocidad;
	}

}
