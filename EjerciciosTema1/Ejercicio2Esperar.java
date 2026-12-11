package EjerciciosTema1;

// EJERCICIO 2 · WAIT: el padre espera a que el hijo termine
//
// Lo que aprendes: que el padre puede quedarse parado hasta que el hijo acabe,
// y que el hijo le devuelve un número (su CÓDIGO DE SALIDA).
//
// Lo que necesitas saber:
//   - waitFor() deja al padre esperando hasta que el hijo termina (operación WAIT).
//   - Devuelve un int: el código de salida del hijo. 0 = todo bien; otro número = error.
//   - waitFor() puede lanzar InterruptedException (si alguien interrumpe la espera),
//     así que hace falta un segundo catch.
//   - El comando "cmd /c exit 3" crea un hijo que no hace nada y termina con código 3.
//     Cada palabra del comando va en su propio String: "cmd", "/c", "exit", "3".
//
// 1) Rellena los huecos COMPLETAR, en orden.
// 2) Ejecútalo:  java Ejercicio2Esperar.java   -> tiene que decir "codigo 3".
// 3) Para pensar:
//    a) Cambia el 3 por un 0. ¿Qué devuelve ahora? ¿Qué significa?
//    b) Cambia el comando por  "ping", "-n", "4", "127.0.0.1"  (un hijo que tarda
//       unos 3 segundos). ¿Cuándo imprime el padre la última línea? ¿Qué código da?
//    c) Quita la línea del waitFor(). ¿Puedes saber ya cómo terminó el hijo?

import java.io.IOException;

public class Ejercicio2Esperar {
    public static void main(String[] args) {
        // COMPLETAR 1: prepara el comando  cmd /c exit 3  (cuatro Strings separados por comas)
        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "exit", "3");

        try {
            Process p = pb.start();
            System.out.println("Padre: he creado al hijo y me quedo esperando...");

            // COMPLETAR 2: espera a que el hijo termine (WAIT) y guarda su código de salida
            int codigo = p.waitFor();

            System.out.println("Padre: el hijo ha terminado con codigo " + codigo);
        } catch (IOException e) {
            System.err.println("No se ha podido crear el proceso");
        } catch (InterruptedException e) {   // COMPLETAR 3: la excepción que puede lanzar waitFor()
            System.err.println("La espera se ha interrumpido");
        }
    }
}