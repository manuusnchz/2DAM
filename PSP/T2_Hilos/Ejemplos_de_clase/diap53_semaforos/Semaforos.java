import java.util.concurrent.Semaphore;

public class Semaforos {
    static int variable = 5;

    static class Sumador extends Thread {
        int aumento;
        Semaphore sem;

        Sumador(int n, Semaphore s) {
            aumento = n;
            sem = s;
        }

        @Override
        public void run() {
            try {
                sem.acquire();      // entra en la SC
                for (int i = 0; i < aumento; i++) {
                    variable++;
                    System.out.println("Suma contador(" + i + "): "
                        + variable);
                }
                sem.release();      // sale y deja entrar a otro
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class Restador extends Thread {
        int aumento;
        Semaphore sem;

        Restador(int n, Semaphore s) {
            aumento = n;
            sem = s;
        }

        @Override
        public void run() {
            try {
                sem.acquire();
                for (int i = 0; i < aumento; i++) {
                    variable--;
                    System.out.println("Resta contador(" + i + "): "
                        + variable);
                }
                sem.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {
        Semaphore s = new Semaphore(1);  // un hilo a la vez
        Sumador c1 = new Sumador(3, s);
        Restador c2 = new Restador(4, s);

        c1.start();
        c2.start();

        c1.join();      // sin join, el main imprimiría
        c2.join();      // antes de que acaben

        System.out.println("Final contador: " + variable);
    }
}
