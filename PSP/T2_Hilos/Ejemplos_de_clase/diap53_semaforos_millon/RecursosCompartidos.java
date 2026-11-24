import java.util.concurrent.Semaphore;

public class RecursosCompartidos {
    static int variable = 0;
    static Semaphore sem = new Semaphore(1);   // un hilo a la vez

    static class Sumador extends Thread {
        int aumento;

        Sumador(int n) {
            aumento = n;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < aumento; i++) {
                    sem.acquire();          // entra en la sección crítica
                    int aux = variable;
                    aux = aux + 1;
                    variable = aux;
                    sem.release();          // sale y deja entrar al otro
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class Restador extends Thread {
        int aumento;

        Restador(int n) {
            aumento = n;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < aumento; i++) {
                    sem.acquire();
                    int aux = variable;
                    aux = aux - 1;
                    variable = aux;
                    sem.release();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {
        Sumador c1 = new Sumador(1000000);
        Restador c2 = new Restador(1000000);

        c1.start();
        c2.start();
        c1.join();      // esperamos a los dos hilos
        c2.join();      // antes de mirar el resultado
        System.out.println("Contador: " + variable);
    }
}
