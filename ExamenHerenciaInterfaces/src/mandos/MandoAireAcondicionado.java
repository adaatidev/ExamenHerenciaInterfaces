package mandos;

/**
 * Subclase MandoAireAcondicionado que hereda de Mando e implementa la interfaz
 * ModificarVelocidad
 */
public class MandoAireAcondicionado extends Mando implements ModificarVelocidad {

	// Variables propias de esta clase
	private String modos[] = { "FRÍO", "CALOR" };
	private int modoActual = 0;
	private double temperatura = 21.0;
	private int velocidad = 0;

	// Constructor con parámetros
	public MandoAireAcondicionado(int modelo, double precio) {
		super(modelo, precio);
	}

	/**
	 * Método para cambiar el modo, el modo se suma uno así que pasa al siguiente
	 * modo y se divide entre la longitud del array (2) para que siempre vuelva a
	 * ser 0
	 */
	public void cambiarModo() {
		modoActual = (modoActual + 1) % modos.length;
	}

	/**
	 * Método para cambiarle la temperatura
	 * 
	 * @param temperatura double introducido por el usuario
	 */
	public void cambiarTemperatura(double temperatura) {
		this.temperatura = temperatura;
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
		this.velocidad = Math.min(5, velocidad++);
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
		return "[MANDO AIRE ACONDICIONADO] Modelo: " + this.getModelo() + " | Precio: " + this.getPrecio()
				+ " | Modo actual: " + modoActual + "| Temperatura: " + temperatura + "| Velocidad: " + velocidad;
	}

}
