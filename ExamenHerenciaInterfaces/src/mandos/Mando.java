package mandos;

/**
 * Clase abstracta de Mando con sus métodos + método abstracto
 */
public abstract class Mando implements Comparable<Mando> {

	// Variables que tienen todos los mandos
	private int modelo;
	private double precio;
	private boolean encendido;

	// Constructor con parámetros
	public Mando(int modelo, double precio) {
		this.modelo = modelo;
		this.precio = precio;
		this.encendido = false;
	}

	// Getters y setters necesarios
	public int getModelo() {
		return modelo;
	}

	public double getPrecio() {
		return precio;
	}

	/**
	 * Método para encender el mando, cambia el booleano de encendido a true
	 */
	public void encender() {
		this.encendido = true;
	}

	/**
	 * Método para apagar el mando, cambia el booleano de encendido a false
	 */
	public void apagar() {
		this.encendido = false;
	}

	/**
	 * Método para comprobar si un mando está encendido o no
	 * 
	 * @return boolean encendido
	 */
	public boolean isEncendido() {
		return encendido;
	}

	/**
	 * Método equals para comparar los mandos por modelo, devuelve true si son
	 * iguales, false si no
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mando other = (Mando) obj;
		return modelo == other.modelo;
	}

	/**
	 * Método compareTo para ordenar los mandos por modelo
	 */
	@Override
	public int compareTo(Mando otro) {
		return Double.compare(this.modelo, otro.modelo);
	}

	/**
	 * Método abstract toString para todas las clases que imprime la información del
	 * mando
	 */
	@Override
	public abstract String toString();

}
