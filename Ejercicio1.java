public class Ejercicio1{
    public static void main(String[] args) {
        TareaFibonacci tarea = new TareaFibonacci(10);
        Thread hilo = new Thread(tarea);
        hilo.start();
    }
}

class TareaFibonacci implements Runnable {
    int cantidad;

    TareaFibonacci(int n) {
        cantidad = n;
    }

    @Override
    public void run() {
        int n1 = 1, n2 = 1, suma;
        System.out.println(n1 + " " + n2);
        for (int i = 2; i < cantidad; i++) {
            suma = n1 + n2;
            System.out.println(" " + suma);
            n1 = n2;
            n2 = suma;
        }
        System.out.println();
    }
}
