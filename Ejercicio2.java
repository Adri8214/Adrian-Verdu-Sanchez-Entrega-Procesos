public class Ejercicio2 {
    public static void main(String[] args) {
        Thread tarea1 = new Thread(new TareaLetra(1000, 't'));
        Thread tarea2 = new Thread(new TareaLetra(1000, 'x'));
        Thread tarea3 = new Thread(new TareaLetra(1000, 'a'));

        tarea1.start();
        tarea2.start();
        tarea3.start();
    }
}

class TareaLetra implements Runnable {
    int numero;
    char letra;

    TareaLetra(int n, char l) {
        numero = n;
        letra = l;

    }

    @Override
    public void run() {
        for (int i = 0; i < numero; i++) {
            System.out.println(letra + "");
        }
    }
}
