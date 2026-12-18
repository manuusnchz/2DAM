# Chatea con netcat: sockets TCP y UDP desde la terminal

**Nombre:** COMPLETAR 1

> Trabajo individual, en Linux. Las respuestas sobre opciones salen de `man nc`
> (busca con `/palabra`, `n` para la siguiente coincidencia y `q` para salir).
> Responde con tus palabras y pega siempre la salida **real** de tu terminal.
>
> **Entrega:** sube este archivo, completado, a tu repositorio de PSP.

## 0. Preparación

**0.1** Pega la salida de `nc -h 2>&1 | head -1` (debe decir *OpenBSD netcat*) y la de `man -w nc`:

```
COMPLETAR 2
```

**0.2** ¿Cuál es tu IP en la red del aula? (`ip a`: no vale la `127.0.0.1`)

COMPLETAR 3

## 1. Leyendo el manual

**1.1** Lee NAME y DESCRIPTION. Explica con tus palabras qué es `nc` y para qué sirve.

COMPLETAR 4

**1.2** Explica qué hacen estas opciones: `-l`, `-u`, `-v`, `-k`, `-N` y `-z`.

COMPLETAR 5

## 2. Chat contigo mismo (TCP)

Abre dos terminales.

- Terminal 1 (servidor): `nc -l -v 5000`
- Terminal 2 (cliente): `nc -v 127.0.0.1 5000`

Escribe varias líneas en cada terminal. Sin cerrar el chat, abre una tercera terminal y ejecuta `ss -tn | grep 5000`.

**2.1** Pega la salida de las tres terminales:

```
COMPLETAR 6
```

**2.2** En la salida de `ss`, ¿qué puerto usa el servidor y qué puerto usa el cliente? ¿Quién ha elegido el puerto del cliente?

COMPLETAR 7

**2.3** Cierra el chat. Ahora lanza solo el cliente, sin servidor: `nc -v 127.0.0.1 5000`. Pega la salida y explica qué ha pasado. ¿Quién tiene que arrancar primero?

COMPLETAR 8

## 3. Ahora con UDP

- Terminal 1: `nc -u -l -v 5001`
- Terminal 2: `nc -u -v 127.0.0.1 5001`

**3.1** ¿Funciona el chat? Pega la salida de las dos terminales.

```
COMPLETAR 9
```

**3.2** Cierra las dos. Lanza solo el cliente UDP (`nc -u -v 127.0.0.1 5001`) y escribe algo. ¿Da error, como en el 2.3? ¿Por qué crees que pasa esto?

COMPLETAR 10

**3.3** Completa la tabla:

| | TCP | UDP |
|---|---|---|
| ¿Hay conexión antes de enviar? | COMPLETAR 11 | COMPLETAR 12 |
| ¿Te avisa si no hay nadie al otro lado? | COMPLETAR 13 | COMPLETAR 14 |
| ¿Qué tipo de socket es (stream o datagram)? | COMPLETAR 15 | COMPLETAR 16 |

## 4. Chat con un compañero (en clase)

Uno hace de servidor (`nc -l -v 5000`) y el otro se conecta a su IP (`nc -v SU_IP 5000`). Después, cambiad los papeles.

**4.1** ¿Con quién has chateado? Pega un trozo de la conversación y la línea de `ss -tn` en la que aparecen las dos IP:

```
COMPLETAR 17
```

**4.2** Si no conseguisteis conectar al principio, ¿qué falló y cómo lo arreglasteis? Si funcionó a la primera, explica qué habría pasado si tu compañero hubiera escrito mal tu IP o el puerto.

COMPLETAR 18

## 5. Reto: enviar un fichero

Lee la sección DATA TRANSFER de `man nc`.

**5.1** Envía un fichero de texto de una terminal a otra (o al equipo de un compañero). Pega los dos comandos que has usado y el contenido del fichero recibido:

```
COMPLETAR 19
```

**5.2** ¿Para qué sirve aquí la opción `-N`? ¿Qué pasa si no la pones?

COMPLETAR 20

## 6. Y en Java…

**6.1** Mirando las diapositivas 34–40 del Tema 3, ¿qué hace `nc -l` en el esquema del servidor stream (`bind`, `listen`, `accept`…)? ¿Y `nc` sin `-l` en el del cliente?

COMPLETAR 21

**6.2** Busca qué hace la opción `-z`. Pruébala **solo contra tu propio equipo** (`nc -zv 127.0.0.1 1-1024 2>&1 | grep succeeded`) y pega la salida (si no sale nada, ¿qué significa?). ¿Por qué no debes usarla contra equipos ajenos sin permiso?

COMPLETAR 22
