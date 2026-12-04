class MiHilo implements Runnable {
    Thread hilo;

    MiHilo() {
        hilo = new Thread(this, "Nuevo hilo"); // el Thread que ejecutará nuestro run()
        System.out.println("Creando mi primer hilo: " + hilo);
        hilo.start(); // se crea el hilo y empieza run()
    }

    public void run() { // lo que hace el hilo
        System.out.println("Hola desde el hilo creado!!!");
        System.out.println("Hilo terminado");
    }
}

public class PrimerHilo {
    public static void main(String[] args) {
        new MiHilo();
        System.out.println("Hola desde el hilo principal!");
        System.out.println("Proceso terminado");
    }
}