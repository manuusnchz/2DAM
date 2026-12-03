class Contador {
    private int c = 0;

    Contador(int numero) {
        c = numero;
    }

    public synchronized void incrementar() {
        c++;
    }

    public synchronized void decrementar() {
        c--;
    }

    public synchronized int valor() {
        return c;
    }
}

public class PruebaContador {
    public static void main(String[] args)
            throws InterruptedException {
        Contador cont = new Contador(0);
        Thread a = new Thread() { public void run() { for (int i = 0; i < 1000000; i++) cont.incrementar(); } };
        Thread b = new Thread() { public void run() { for (int i = 0; i < 1000000; i++) cont.decrementar(); } };
        a.start(); b.start(); a.join(); b.join();
        System.out.println(cont.valor());
    }
}
