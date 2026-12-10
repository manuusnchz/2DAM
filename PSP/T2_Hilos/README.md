# Tema 2 · Hilos

## Teoría

| Material | Qué es |
| --- | --- |
| [Teoría (diapositivas)](Teoria/PSP_Tema2_Hilos.pdf) | Conceptos, gestión y planificación de hilos (`Runnable`, `Thread`, `join`, `sleep`, prioridades), sincronización, sección crítica, semáforos y monitores, con ejercicios resueltos |

## Ejercicios

| Hoja | Contenido |
| --- | --- |
| [Ejercicios de hilos 1–3](Ejercicios/PSP_T2_Ejercicios_hilos_1-3.pdf) | Fibonacci, letras y sumatorias, cada uno con `Runnable` y con `Thread` |
| [Ejercicio 4 · Plantilla para completar](Ejercicios/Ejercicio4_semaforos/EjercicioSemaforos.java) | Contar vocales con 5 hilos y un semáforo: rellenad los huecos marcados con `COMPLETAR`. Para ejecutarlo: `java EjercicioSemaforos.java` |
| [Ejercicio 5 · Plantilla para completar](Ejercicios/Ejercicio5_monitores/VocalesMonitores.java) | El ejercicio 4 con un monitor (`synchronized`) en lugar del semáforo: rellenad los huecos marcados con `COMPLETAR`. Para ejecutarlo: `java VocalesMonitores.java` |
| [Ejercicio 4 · Solución de Jorge Martín](Ejercicios/Ejercicio4_semaforos/Solucion_Jorge_Martin/EjercicioSemaforos.java) | Una solución del alumnado, tal cual la entregó: semáforo con 1 permiso que protege solo `cantidad++` |
| [Ejercicio 5 · Solución de Jorge Martín](Ejercicios/Ejercicio5_monitores/Solucion_Jorge_Martin/VocalesMonitores.java) | Una solución del alumnado, tal cual la entregó: método `static synchronized sumarVocal()` |

## Prácticas

| Práctica | Contenido |
| --- | --- |
| [Práctica 1 · Restaurante de comida rápida](Practicas/PSP_Practica_1_Restaurante_Semaforos.pdf) | Simulación con semáforos de un restaurante con pizzero, bocatero y clientes (temas 1 y 2) |
| [Práctica 1 · Aclaraciones, diseño y criterios](Practicas/P1_Aclaraciones_y_diseno.pdf) | **Leer antes de empezar.** Entrega en vuestro repositorio, carpeta `P1_Restaurante/`, hasta el **domingo 13/12 a las 23:59** (no por ZIP ni campus virtual) |

## Ejemplos de examen

| Ejemplo | Contenido |
| --- | --- |
| [Ejemplo de examen · práctica difícil](Ejemplos_examen/Ejemplo_examen_practica_dificil.png) | Cafetería con semáforos: un cocinero fabrica bocadillos, magdalenas y tostadas en un almacén de 3 casilleros y los clientes compran un producto aleatorio (5 puntos) |

## Ejemplos de clase

Cada ejemplo está en su propia carpeta (el número es la diapositiva del tema). Para ejecutarlo, entrad en la carpeta y usad `java Fichero.java`.

| Carpeta | Qué enseña |
| --- | --- |
| [`diap26_sin_esperas`](Ejemplos_de_clase/diap26_sin_esperas/) | El hilo y el `main` escriben a la vez: las X y las Y salen mezcladas |
| [`diap27_durmiendo`](Ejemplos_de_clase/diap27_durmiendo/) | El `main` duerme con `Thread.sleep()`: el hilo se adelanta, pero no hay orden garantizado |
| [`diap27_con_join`](Ejemplos_de_clase/diap27_con_join/) | El `main` espera con `join()`: primero todas las Y y después todas las X |
| [`diap31_prioridades`](Ejemplos_de_clase/diap31_prioridades/) | Prioridad 10 frente a 1: avanzan casi a la par (tarda unos 10 s) |
| [`diap34_recursos_compartidos`](Ejemplos_de_clase/diap34_recursos_compartidos/) | Dos hilos suman 3 y restan 4 a la misma variable |
| [`diap34_recursos_compartidos_millon`](Ejemplos_de_clase/diap34_recursos_compartidos_millon/) | Lo mismo con 1.000.000: **condición de carrera**, sale un número distinto cada vez |
| [`diap35_recursos_compartidos_mensajes`](Ejemplos_de_clase/diap35_recursos_compartidos_mensajes/) | Cada hilo escribe lo que hace: se ve cómo se pierden actualizaciones |
| [`diap53_semaforos`](Ejemplos_de_clase/diap53_semaforos/) | Suma 3 y resta 4 con un semáforo: primero todas las sumas y luego todas las restas, y el final siempre es 4 |
| [`diap53_semaforos_millon`](Ejemplos_de_clase/diap53_semaforos_millon/) | El experimento del millón con un semáforo (`acquire()` y `release()`): **siempre sale 0** |
| [`diap55_vocales_sin_semaforo`](Ejemplos_de_clase/diap55_vocales_sin_semaforo/) | Ejercicio 4 **sin semáforo** y con la frase repetida 100.000 veces: salen muchas menos de 2.200.000 vocales, distinto cada vez |
| [`diap55_vocales_con_semaforo`](Ejemplos_de_clase/diap55_vocales_con_semaforo/) | Lo mismo con un semáforo: **siempre 2.200.000** |
| [`diap59_monitores`](Ejemplos_de_clase/diap59_monitores/) | Métodos `static synchronized` para sumar y restar: siempre sale 6 |
| [`diap62_contador_sincronizado`](Ejemplos_de_clase/diap62_contador_sincronizado/) | El experimento del millón con una clase `Contador` de métodos `synchronized`: **siempre sale 0** |
| [`diap67_operaciones_sin_sincronizar`](Ejemplos_de_clase/diap67_operaciones_sin_sincronizar/) | 10 hilos suman y restan sin sincronizar: salen líneas cuyas cuentas no cuadran |
| [`diap67_operaciones_sincronizado`](Ejemplos_de_clase/diap67_operaciones_sincronizado/) | Lo mismo con `synchronized (mutex1)`: todas las líneas cuadran |

[⬅ Volver al inicio](../README.md)
