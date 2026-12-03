public class Monitores {
    static int variable;

    synchronized static void sumar(int n) {
        for (int i = 0; i < n; i++) {
            variable++;
        }
    }

    synchronized static void restar(int n) {
        for (int i = 0; i < n; i++) {
            variable--;
        }
    }

    static class Restador extends Thread {
        public void run() { restar(3); }
    }

    static class Sumador extends Thread {
        public void run() { sumar(4); }
    }

    public static void main(String[] args)
            throws InterruptedException {
        variable = 5;
        Restador h1 = new Restador();
        Sumador h2 = new Sumador();
        h1.start();
        h2.start();
        h1.join();
        h2.join();
        System.out.println("Variable vale " + variable);
    }
}
