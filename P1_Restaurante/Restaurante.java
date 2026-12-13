import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Restaurante {
    static final int SEGUNDO = 1000;
    static final int PRECIO_PIZZA = 12;
    static final int PRECIO_BOCADILLO = 6;

    static int pizzas = 0;
    static int bocadillos = 0;

    static int pizzasVendidas = 0;
    static int bocadillosVendidos = 0;
    static int recaudado = 0;

    static volatile boolean abierto = true;

    static Semaphore mostradorPizzas = new Semaphore(1);
    static Semaphore mostradorBocatas = new Semaphore(1);
    static Semaphore caja = new Semaphore(1);

    public static void main(String[] args) throws InterruptedException {
        int numClientes = pedirNumeroClientes();

        System.out.println("*** El restaurante abre ***");
        Pizzero pizzero = new Pizzero();
        Bocatero bocatero = new Bocatero();
        pizzero.start();
        bocatero.start();

        Cliente[] clientes = new Cliente[numClientes];
        for (int i = 0; i < clientes.length; i++) {
            clientes[i] = new Cliente(i + 1);
            clientes[i].start();
        }

        for (Cliente cliente : clientes) {
            cliente.join();
        }

        abierto = false;
        System.out.println("*** No quedan clientes: el restaurante cierra ***");
        pizzero.join();
        bocatero.join();

        System.out.println();
        System.out.println("===== RESUMEN =====");
        System.out.println("Pizzas vendidas:     " + pizzasVendidas);
        System.out.println("Bocadillos vendidos: " + bocadillosVendidos);
        System.out.println("Dinero recaudado:    " + recaudado + " euros");
    }

    static int pedirNumeroClientes() {
        Scanner teclado = new Scanner(System.in);
        int numero = 0;
        while (numero < 1) {
            System.out.print("Clientes que entran en el restaurante (al menos 1): ");
            if (teclado.hasNextInt()) {
                numero = teclado.nextInt();
            } else {
                teclado.next();
            }
        }
        return numero;
    }
}

class Pizzero extends Thread {
    Pizzero() {
        super("Pizzero");
    }

    @Override
    public void run() {
        try {
            while (Restaurante.abierto) {
                System.out.println(getName() + ": estira la masa");
                Thread.sleep(2 * Restaurante.SEGUNDO);
                System.out.println(getName() + ": pone los ingredientes");
                Thread.sleep(1 * Restaurante.SEGUNDO);
                System.out.println(getName() + ": cocina la pizza");
                Thread.sleep(5 * Restaurante.SEGUNDO);

                if (Restaurante.abierto) {
                    System.out.println(getName() + ": pizza terminada, la lleva al mostrador");
                    Restaurante.mostradorPizzas.acquire();
                    Restaurante.pizzas++;
                    Restaurante.mostradorPizzas.release();
                }
            }
            System.out.println(getName() + ": han cerrado, se va a casa");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Bocatero extends Thread {
    Bocatero() {
        super("Bocatero");
    }

    @Override
    public void run() {
        try {
            while (Restaurante.abierto) {
                System.out.println(getName() + ": corta el pan");
                Thread.sleep(1 * Restaurante.SEGUNDO);
                System.out.println(getName() + ": pone mayonesa en el pan");
                Thread.sleep(1 * Restaurante.SEGUNDO);
                System.out.println(getName() + ": pone el resto de ingredientes");
                Thread.sleep(2 * Restaurante.SEGUNDO);
                System.out.println(getName() + ": envuelve el bocadillo");
                Thread.sleep(3 * Restaurante.SEGUNDO);

                if (Restaurante.abierto) {
                    System.out.println(getName() + ": bocadillo terminado, lo lleva al mostrador");
                    Restaurante.mostradorBocatas.acquire();
                    Restaurante.bocadillos++;
                    Restaurante.mostradorBocatas.release();
                }
            }
            System.out.println(getName() + ": han cerrado, se va a casa");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Cliente extends Thread {
    Cliente(int numero) {
        super("Cliente " + numero);
    }

    @Override
    public void run() {
        try {
            System.out.println(getName() + ": entra y mira la carta");
            Random azar = new Random();
            boolean quierePizza = azar.nextBoolean();
            int cantidad = azar.nextInt(4) + 1;
            Thread.sleep(10 * Restaurante.SEGUNDO);

            String producto;
            int precio;
            Semaphore mostrador;
            if (quierePizza) {
                producto = "pizza(s)";
                precio = Restaurante.PRECIO_PIZZA;
                mostrador = Restaurante.mostradorPizzas;
            } else {
                producto = "bocadillo(s)";
                precio = Restaurante.PRECIO_BOCADILLO;
                mostrador = Restaurante.mostradorBocatas;
            }
            System.out.println(getName() + ": quiere " + cantidad + " " + producto);

            int faltan = cantidad;
            while (faltan > 0) {
                int cogidos;

                mostrador.acquire();
                if (quierePizza) {
                    cogidos = Math.min(faltan, Restaurante.pizzas);
                    Restaurante.pizzas -= cogidos;
                } else {
                    cogidos = Math.min(faltan, Restaurante.bocadillos);
                    Restaurante.bocadillos -= cogidos;
                }
                mostrador.release();

                faltan -= cogidos;
                System.out.println(getName() + ": coge " + cogidos + " " + producto
                        + ", le faltan " + faltan);
                if (faltan > 0) {
                    System.out.println(getName() + ": espera 10 segundos");
                    Thread.sleep(10 * Restaurante.SEGUNDO);
                }
            }

            int total = cantidad * precio;
            Restaurante.caja.acquire();
            if (quierePizza) {
                Restaurante.pizzasVendidas += cantidad;
            } else {
                Restaurante.bocadillosVendidos += cantidad;
            }
            Restaurante.recaudado += total;
            Restaurante.caja.release();

            System.out.println(getName() + ": paga " + total + " euros por " + cantidad + " "
                    + producto + " y se despide");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
