class VGlobal {
    public static int v = 0;
}

class Operaciones extends Thread {
    int numero;
    private static Object mutex1 = new Object();

    Operaciones(int n) {
        numero = n;
    }

    public void sumar() {
        synchronized (mutex1) {
            System.out.print(VGlobal.v + " + " + numero + " = ");
            VGlobal.v += numero;
            System.out.println(VGlobal.v);
        }
    }

    public void restar() {
        synchronized (mutex1) {
            System.out.print(VGlobal.v + " - " + numero + " = ");
            VGlobal.v -= numero;
            System.out.println(VGlobal.v);
        }
    }

    @Override
    public void run() {
        if (numero % 2 == 0) sumar();
        else restar();
    }
}

public class EjemploOperaciones {
    public static void main(String[] args)
            throws InterruptedException {
        Operaciones[] op = new Operaciones[10];
        for (int i = 0; i < 10; i++) {
            op[i] = new Operaciones(i + 1);
            op[i].start();
        }
        for (int i = 0; i < 10; i++) {
            op[i].join();
        }
        System.out.println("Variable vale: " + VGlobal.v);
    }
}
