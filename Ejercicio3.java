public class Ejercicio3 {
    public static void main(String[] args) {
       Thread tarea1 = new Thread(new TareaSumatoria("primero", 24));
       Thread tarea2 = new Thread( new TareaSumatoria("segundo", 34));
       Thread tarea3 = new Thread( new TareaSumatoria("tercero", 14));
        
       tarea1.start();
       tarea2.start();
       tarea3.start();
    }
}

class TareaSumatoria implements Runnable {
    int numero;
    String nombre;

    TareaSumatoria(String s, int n) {
        numero = n;
        nombre = s;
    }

    @Override
    public void run() {
        int sumatoria = numero;
        for (int i = 1; i < numero; i++) {
            sumatoria += i;
        }
        System.out.println("Suma calculada por el hilo " + nombre + ": " + sumatoria);
    }
}
