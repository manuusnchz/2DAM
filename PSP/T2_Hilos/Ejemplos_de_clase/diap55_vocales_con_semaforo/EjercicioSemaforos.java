// Ejercicio 4 CON semáforo y el mismo texto largo: siempre 2200000.
// Compáralo con Vocales_sin_semaforo: solo cambian las líneas marcadas con <--.
import java.util.concurrent.Semaphore;   // <--

public class EjercicioSemaforos {
    static Semaphore sem = new Semaphore(1);   // <-- un hilo a la vez
    static String cadena;
    static int cantidad = 0;

    static class Contador extends Thread {
        char letra;

        Contador(char l) {
            letra = l;
        }

        @Override
        public void run() {
            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == letra) {
                    try {
                        sem.acquire();      // <--
                        cantidad++;         // sección crítica
                        sem.release();      // <--
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {
        // la frase de la diapositiva (22 vocales) repetida 100.000 veces
        cadena = ("en un lugar de la mancha "
            + "de cuyo nombre no quiero acordarme").repeat(100000);
        Contador[] contadores = {
            new Contador('a'), new Contador('e'),
            new Contador('i'), new Contador('o'),
            new Contador('u')
        };
        for (Contador c : contadores) {
            c.start();
        }
        for (Contador c : contadores) {
            c.join();
        }
        System.out.println("Se han encontrado " + cantidad
                + " vocales (deberían ser 2200000)");
    }
}
