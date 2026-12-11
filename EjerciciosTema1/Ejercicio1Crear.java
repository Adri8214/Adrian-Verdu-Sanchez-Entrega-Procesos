package EjerciciosTema1;

// EJERCICIO 1 · CREATE: crear un proceso hijo
//
// Lo que aprendes: que tu programa Java (el PADRE) puede pedirle al sistema
// operativo que cree OTRO proceso (el HIJO), por ejemplo la calculadora.
//
// Lo que necesitas saber:
//   - ProcessBuilder prepara el comando que quieres lanzar. Todavía no se ejecuta nada.
//   - start() le pide al SO que cree el proceso hijo (operación CREATE) y
//     te devuelve un objeto Process para controlarlo.
//   - Si el SO no puede crearlo (no existe, no hay permisos...), start() lanza
//     una IOException. Por eso va dentro de un try/catch.
//
// 1) Rellena los huecos COMPLETAR, en orden.
// 2) Ejecútalo:  java Ejercicio1Crear.java   -> se abre la calculadora.
// 3) Para pensar:
//    a) Fíjate en que el padre imprime "termino" y se acaba, pero la calculadora
//       sigue abierta. ¿Qué dice el tema sobre los hijos cuando muere el padre en la JVM?
//    b) Cambia "calc.exe" por "programa_inventado.exe". ¿Qué sale? ¿Por qué?

import java.io.IOException;

public class Ejercicio1Crear {
    public static void main(String[] args) {
        // COMPLETAR 1: prepara el comando "calc.exe" con un ProcessBuilder
        ProcessBuilder pb = new ProcessBuilder("calc.exe");

        try {
            // COMPLETAR 2: crea el proceso hijo (CREATE) y guárdalo en p
            Process p = pb.start();

            System.out.println("Padre: he creado el proceso hijo");
        } catch (IOException ex) {   // COMPLETAR 3: ¿qué excepción lanza start() si no puede crearlo?
            System.err.println("No se ha podido crear el proceso: " + ex.getMessage());
        }
        System.out.println("Padre: termino");
    }
}
