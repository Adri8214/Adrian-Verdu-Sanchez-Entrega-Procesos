package EjerciciosTema1;

// EJERCICIO 6 · El padre ESCRIBE al hijo (getOutputStream)
//
// Lo que aprendes: el padre también puede MANDARLE datos al hijo, escribiendo
// en la entrada estándar (stdin) del hijo. Es como si alguien tecleara por él.
//
// Lo que necesitas saber:
//   - Otra vez, piensa como el padre:
//       lo que el padre SACA (su output) al hijo le ENTRA  -> p.getOutputStream()
//   - Para escribir texto cómodamente se envuelve en un BufferedWriter:
//       new BufferedWriter(new OutputStreamWriter( ...el flujo... ))
//   - bw.write("texto") escribe; bw.newLine() salta de línea.
//   - bw.close() es IMPRESCINDIBLE: le dice al hijo "ya no te mando nada más".
//     Sin él, el hijo se queda esperando más datos para siempre.
//   - El comando "sort" de Windows lee líneas por su entrada y las devuelve
//     ordenadas alfabéticamente por su salida.
//
// 1) Rellena los huecos COMPLETAR, en orden.
// 2) Ejecútalo:  java Ejercicio6Escribir.java
//    Tienen que salir ordenadas: manzana, pera, uva.
// 3) Para pensar:
//    a) Comenta la línea del bw.close(). ¿Qué pasa? ¿Por qué?
//    b) Este programa usa los dos sentidos: ¿qué método usa para hablarle al hijo
//       y cuál para escucharle?

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Ejercicio6Escribir {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("sort");
        try {
            Process p = pb.start();

            // COMPLETAR 1: crea un BufferedWriter que escriba en la ENTRADA del hijo
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(p.getOutputStream()));

            bw.write("pera");
            bw.newLine();
            bw.write("manzana");
            bw.newLine();
            bw.write("uva");
            bw.newLine();

            // COMPLETAR 2: avisa al hijo de que ya no le vas a mandar nada más
            bw.close();

            // COMPLETAR 3: crea un BufferedReader que lea la SALIDA del hijo
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("El hijo devuelve: " + linea);
            }
            System.out.println("Codigo de salida: " + p.waitFor());
        } catch (IOException e) {
            System.err.println("No se ha podido crear el proceso");
        } catch (InterruptedException e) {
            System.err.println("Espera interrumpida");
        }
    }
}
