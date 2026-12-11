package EjerciciosTema1;

// EJERCICIO 4 · El padre LEE lo que el hijo escribe (getInputStream)
//
// Lo que aprendes: un proceso hijo de Java no tiene ventana ni consola propia.
// Lo que escribe "por pantalla" (su salida estándar, stdout) le llega al PADRE,
// y el padre lo puede leer línea a línea.
//
// Lo que necesitas saber:
//   - Piensa SIEMPRE desde el punto de vista del padre:
//       lo que el hijo SACA (su output) al padre le ENTRA  -> p.getInputStream()
//   - Para leer línea a línea se envuelve en un BufferedReader:
//       new BufferedReader(new InputStreamReader( ...el flujo... ))
//   - br.readLine() devuelve la siguiente línea, o null cuando el hijo ya no
//     tiene nada más que decir.
//   - El comando "cmd /c dir /b" lista los nombres de los ficheros de la carpeta.
//
// 1) Rellena los huecos COMPLETAR, en orden.
// 2) Ejecútalo desde esta carpeta:  java Ejercicio4LeerSalida.java
//    Tienen que salir los nombres de los ficheros de los ejercicios.
// 3) Para pensar:
//    a) ¿Por qué el bucle termina solo? ¿Qué devuelve readLine() al final?
//    b) Cambia "getInputStream" por "getOutputStream". ¿Compila? ¿Por qué?
//    c) Añade debajo del ProcessBuilder:  pb.directory(new java.io.File("C:\\"));
//       ¿Qué ficheros lista ahora? (directory() es el directorio de trabajo del hijo.)

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio4LeerSalida {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", "/b");
        try {
            Process p = pb.start();

            // COMPLETAR 1: crea un BufferedReader que lea la SALIDA del hijo
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));

            String linea;
            int contador = 0;
            // COMPLETAR 2: lee una línea en cada vuelta hasta que no queden (null)
            while ((linea = br.readLine()) != null) {
                contador++;
                System.out.println("El hijo dice: " + linea);
            }

            // COMPLETAR 3: espera al hijo y guarda su código de salida
            int codigo = p.waitFor();

            System.out.println("Lineas leidas: " + contador + " | codigo de salida: " + codigo);
        } catch (IOException e) {
            System.err.println("No se ha podido crear el proceso");
        } catch (InterruptedException e) {
            System.err.println("Espera interrumpida");
        }
    }
}

