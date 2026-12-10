public class EjercicioPrueba implements Runnable{
    Thread hilo;

    EjercicioPrueba() {
        hilo = new Thread(this, "Nuevo hilo");
        System.out.println("Creando mi primer hilo: " + hilo);
        hilo.start();
    }

    public void run() {
        System.out.println("Hola desde el hilo creado!!!");
        System.out.println("Hilo terminado");
    }

        public static void main(String[] args) {
            new EjercicioPrueba();
            System.out.println("Hola desde el hilo principal"); 
            System.out.println("Proceso terminado"); 
            
        }
    }
