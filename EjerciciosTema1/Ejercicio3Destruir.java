package EjerciciosTema1;

// EJERCICIO 3 · Runtime.exec() y DESTROY: el padre mata al hijo
//
// Lo que aprendes: la OTRA forma de crear un proceso (Runtime) y cómo el padre
// puede terminar al hijo cuando quiera, sin esperar a que acabe.
//
// Lo que necesitas saber:
//   - Runtime.getRuntime() te da el "entorno" de la JVM. Su método exec(comando)
//     crea el proceso hijo, igual que pb.start() (operación CREATE).
//   - isAlive() devuelve true si el hijo sigue vivo y false si ya terminó.
//   - destroy() termina al hijo (operación DESTROY). El SO lo elimina y libera
//     sus recursos. Después hacemos waitFor() para asegurarnos de que ya ha muerto.
//   - El comando "ping -n 10 127.0.0.1" es un hijo que tarda unos 9 segundos
//     en terminar: así nos da tiempo a matarlo antes.
//
// 1) Rellena los huecos COMPLETAR, en orden.
// 2) Ejecútalo:  java Ejercicio3Destruir.java
//    Tiene que salir: true, true y, después del destroy(), false.
// 3) Para pensar:
//    a) ¿Por qué el programa tarda unos 2 segundos y no 9?
//    b) Quita la línea del destroy(). ¿Cuánto tarda ahora? ¿Qué código de salida da?

import java.io.IOException;

public class Ejercicio3Destruir {
    public static void main(String[] args) {
        // COMPLETAR 1: consigue el objeto Runtime de la JVM
        Runtime runtime = Runtime.getRuntime();

        try {
            // COMPLETAR 2: crea el hijo con exec() usando este comando:
            //              new String[] {"ping", "-n", "10", "127.0.0.1"}
            Process p = runtime.exec(new String[] {"ping", "-n", "10", "127.0.0.1"});

            System.out.println("Al crearlo, esta vivo? " + p.isAlive());
            Thread.sleep(2000);   // el padre espera 2 segundos sin hacer nada
            System.out.println("Tras 2 segundos, esta vivo? " + p.isAlive());

            // COMPLETAR 3: termina al hijo (DESTROY)
            p.destroy();

            int codigo = p.waitFor();   // esperamos a que el SO lo haya eliminado
            // COMPLETAR 4: imprime si el hijo sigue vivo (igual que las líneas de arriba)

            System.out.println("Tras destroy(), esta vivo? " + p.isAlive());

            System.out.println("Codigo de salida: " + codigo);
        } catch (IOException e) {
            System.err.println("No se ha podido crear el proceso");
        } catch (InterruptedException e) {
            System.err.println("Espera interrumpida");
        }
    }
}
