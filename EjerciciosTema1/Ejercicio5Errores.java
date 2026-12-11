package EjerciciosTema1;

// EJERCICIO 5 · La salida de ERROR del hijo (getErrorStream y redirectErrorStream)
//
// Lo que aprendes: todo proceso tiene TRES canales: entrada (stdin), salida (stdout)
// y salida de error (stderr). Los errores NO llegan por el mismo sitio que la
// salida normal... a menos que los juntes.
//
// Lo que necesitas saber:
//   - p.getInputStream()  -> el padre lee la salida NORMAL del hijo (stdout)
//   - p.getErrorStream()  -> el padre lee la salida de ERROR del hijo (stderr)
//   - pb.redirectErrorStream(true)  -> junta los errores con la salida normal:
//       entonces TODO llega por getInputStream(). Se pone ANTES de start().
//   - "cmd /c dir /b carpeta_que_no_existe" es un hijo que falla a propósito:
//     escribe un error y termina con código 1.
//
// 1) Rellena los huecos COMPLETAR, en orden.
// 2) Ejecútalo:  java Ejercicio5Errores.java
//    Tiene que salir:  SALIDA DE ERROR: No se encuentra el archivo  y código 1.
// 3) Para pensar:
//    a) Quita las dos barras de la línea  // pb.redirectErrorStream(true);
//       y vuelve a ejecutarlo. ¿Por qué canal llega ahora el error?
//    b) ¿Qué código de salida da el hijo? ¿Qué significa que no sea 0?

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio5Errores {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", "/b", "carpeta_que_no_existe");
        // pb.redirectErrorStream(true);
        try {
            Process p = pb.start();

            // COMPLETAR 1: lector para la salida NORMAL del hijo
            BufferedReader salida = new BufferedReader(new InputStreamReader(p.getInputStream()));

            // COMPLETAR 2: lector para la salida de ERROR del hijo
            BufferedReader errores = new BufferedReader(new InputStreamReader(p.getErrorStream()));

            String linea;
            while ((linea = salida.readLine()) != null) {
                System.out.println("SALIDA NORMAL: " + linea);
            }
            while ((linea = errores.readLine()) != null) {
                System.out.println("SALIDA DE ERROR: " + linea);
            }

            System.out.println("Codigo de salida: " + p.waitFor());
        } catch (IOException e) {
            System.err.println("No se ha podido crear el proceso");
        } catch (InterruptedException e) {
            System.err.println("Espera interrumpida");
        }
    }
}

