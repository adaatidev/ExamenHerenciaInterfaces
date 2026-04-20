package principal;

import mandos.*;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) {

		// Declaración de un array con 5 mandos
		Mando[] inventario = { new MandoTv(1, 10.5), new MandoMinicadena(2, 20.7), new MandoAspiradora(3, 7.2),
				new MandoAireAcondicionado(4, 23.6), new MandoTv(5, 8.9) };

		// Se ordena el array de mandos y se imprime
		System.out.println("--- CATÁLOGO DE MANDOS ORDENADOS POR MODELO ---");
		Arrays.sort(inventario);
		for (Mando m : inventario) {
			System.out.println(m);
		}

		// Acciones requeridas del examen
		System.out.println("--- EJECUTANDO ACCIONES ---");
		for (Mando m : inventario) {
			// Encender el mando
			m.encender();
			try {
				// Si es de TV cambia el canal, sube y baja el volumen
				if (m instanceof MandoTv tv) {
					tv.cambiarCanal(7);
					tv.subirVolumen();
					tv.bajarVolumen();
					// Si es de minicadena sube y baja el volumen
				} else if (m instanceof MandoMinicadena mm) {
					mm.subirVolumen();
					mm.bajarVolumen();
					// Si es de aspiradora sube y baja la velocidad
				} else if (m instanceof MandoAspiradora a) {
					a.subirVelocidad();
					a.bajarVelocidad();
					// Si es de un aire cambia el modo, cambia la temperatura, sube y baja la
					// velocidad
				} else if (m instanceof MandoAireAcondicionado aa) {
					aa.cambiarModo();
					aa.cambiarTemperatura(25);
					aa.subirVelocidad();
					aa.bajarVelocidad();
				}
			} catch (MandoApagadoException e) {
				System.out.println(e);
			}
			System.out.println(m); // Imprime el mando
		}

		// Forzando un caso de error
		System.out.println("--- PRUEBA DE ERROR ---");
		MandoMinicadena prueba = new MandoMinicadena(6, 30.2);
		// Apagar el mando
		prueba.apagar();
		try {
			System.out.println("Intentando subir el volumen con la TV apagada...");
			prueba.subirVolumen();
		} catch (MandoApagadoException e) {
			System.out.println("Capturado con éxito: " + e); // Muestra el mensaje de error
		}
	}
}