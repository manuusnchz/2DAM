[← Volver a 2.º DAM](../)

# Desarrollo de Interfaces (DI)

**2.º DAM · Curso 2026-27** · Profesor: Manuel Peñas Sánchez

Durante el curso construyes **tu propia aplicación de escritorio de gestión** en Java Swing. Es un único proyecto que crece hito a hito. Todo lo explica el **[enunciado del proyecto](Proyecto_DI_Enunciado.pdf)**.

**Horario:** lunes, jueves y viernes (2 h).

---

## 🗓️ Hitos del primer trimestre

| Hito | Qué | Se trabaja en clase | Fecha tope (23:59) | Peso |
| --- | --- | --- | --- | --- |
| **0** | Tu aplicación en papel: ficha y bocetos · [instrucciones](Hito0/) · [ejemplos](Hito0/ejemplos/) | jue 19/11 | lun 23/11 (ampliado por la huelga) | 10 % |
| **1** | Ventanas e inicio de sesión · [retos](Hito1/) | hasta vie 27/11 | dom 29/11 | 25 % |
| **2** | Menú, clase de datos, formulario y validación · [retos](Hito2/) | hasta vie 11/12 | dom 13/12 | 55 % |
| **3** | Mi lista: tus datos en una lista y borrar · [diapositivas](T2_Lenguaje_programacion_interfaces/Sesion08_Diapositivas.pdf) | jue 10/12 (2.ª hora) y vie 11/12 | dom 13/12 | 10 % |

**Cambio del 10/12:** no da tiempo a la tabla, al CSV ni al `.jar`, así que se quedan fuera. **Hito 2** (rúbrica): menú y salida 2 · clase de datos 1,5 · formulario 3 · validación 2,5 · repositorio y README 1. **Hito 3 «Mi lista»**: una `JList` en la ventana principal con lo que das de alta (o 3 de ejemplo si aún no tienes formulario) y un botón Borrar con confirmación; rúbrica: lista 3 · `toString()` 1,5 · contenido 2 · borrar 2,5 · repositorio y README 1. No hay defensas.

Los hitos están pensados para terminarlos en clase. Si no te da tiempo, lo terminas en casa antes de la fecha tope, sin perder nota.

---

## 🗓️ Segundo trimestre

| Tarea | Qué | Se trabaja en clase | Fecha tope (23:59) |
| --- | --- | --- | --- |
| **T8 · Manual de usuario** | El manual de usuario de tu aplicación, en `MANUAL.md` con capturas · [instrucciones](Manual_usuario/Tarea_T8_Manual_de_usuario.pdf) · [plantilla](Manual_usuario/MANUAL_plantilla.md) | lun 14/12 | jue 17/12 |

Cuenta para la nota del **segundo trimestre**. Rúbrica: presentación y arranque 1 · inicio de sesión y ventanas con capturas 3 · tareas paso a paso 2 · mensajes y errores 2 · atajos y preguntas frecuentes 1 · formato en GitHub 1.

---

## 📤 Cómo entregar

1. Un repositorio **público** llamado `DI-Nombre-Apellido` (sin tildes ni espacios), **uno solo para todo el curso**.
2. Pon tu usuario de GitHub, el enlace y tu temática en tu fila de la **[hoja de repositorios de DI](https://docs.google.com/spreadsheets/d/18zV8JIvzLcTHVi6TbB34dGtFSXZj7OixL6HQEfvPIKE/edit)** (Google Sheets). Rellena **solo tu fila**.
3. Estructura obligatoria (proyecto Maven `dam.di` / `proyecto-di`, clase principal `dam.di.Aplicacion`, Java 25):

   ```
   DI-Lucia-Gomez/
   ├── README.md          ← nombre, temática, IDE, usuario y contraseña del login, estado de cada hito
   ├── FICHA.md           ← Hito 0
   ├── .gitignore
   ├── bocetos/           ← fotos del Hito 0
   ├── pom.xml
   └── src/main/java/dam/di/
       └── Aplicacion.java
   ```

4. De cada hito se corrige **el último commit subido antes de su fecha tope**.

---

## 📚 Material

| | |
| --- | --- |
| [Enunciado del proyecto](Proyecto_DI_Enunciado.pdf) | Normas, requisitos de cada hito y evaluación |
| [Diapositivas de la sesión 1 (jue 19/11)](T1_Introduccion_diseno_interfaces/Sesion01_Diapositivas.pdf) | Presentación, T1, «¿Qué falla en esta pantalla?», Hito 0 y puesta en marcha (IDE, proyecto Maven y repositorio) |
| [Diapositivas de la sesión 2 (lun 23/11)](T2_Lenguaje_programacion_interfaces/Sesion02_Diapositivas.pdf) | Arreglar tu repositorio, el diseñador de NetBeans (Matisse), eventos, leer campos, `JOptionPane`, pasar de una ventana a otra y el reto 1 |
| [Diapositivas de la sesión 3 (jue 26/11)](T2_Lenguaje_programacion_interfaces/Sesion03_Diapositivas.pdf) | Layouts (`FlowLayout`, `BorderLayout`, `GridLayout`, Free Design), paneles anidados, «¿Qué layouts ves?», bordes vacíos, tu inicio de sesión ordenado y tu ventana principal |
| [Diapositivas de la sesión 4 (vie 27/11)](T2_Lenguaje_programacion_interfaces/Sesion04_Diapositivas.pdf) | Cerramos el Hito 1: qué pide, cómo se corrige, «Pruébalo como lo voy a probar yo», el repositorio y el README, soluciones a fallos típicos y extras |
| [Diapositivas de la sesión 5 (lun 30/11)](T2_Lenguaje_programacion_interfaces/Sesion05_Diapositivas.pdf) | Empieza el Hito 2: fechas nuevas, la barra de menú en NetBeans (mnemónicos y atajos), «Acerca de», preguntar antes de salir y de tu ficha a una clase Java |
| [Diapositivas de la sesión 6 (jue 3/12)](T2_Lenguaje_programacion_interfaces/Sesion06_Diapositivas.pdf) | El formulario de alta: `JDialog` modal, estructura con layouts, un componente para cada tipo de dato, abrirlo desde el menú y validar antes de guardar |
| [Diapositivas de la sesión 7 (vie 4/12)](T2_Lenguaje_programacion_interfaces/Sesion07_Diapositivas.pdf) | Terminamos el formulario y ponemos la tabla: `JTable` llenándose desde la lista, qué fila ha elegido el usuario, borrar con confirmación, editar con el mismo formulario y la entrega del Hito 2 (tope jue 10/12) |
| [Diapositivas de la sesión 8 (jue 10/12)](T2_Lenguaje_programacion_interfaces/Sesion08_Diapositivas.pdf) | Cambio de planes (sin tabla; pesos nuevos), terminar el Hito 2 y el Hito 3 «Mi lista»: `toString()`, `JList` con `DefaultListModel` y borrar con confirmación |
| [📝 Hoja de repositorios de DI](https://docs.google.com/spreadsheets/d/18zV8JIvzLcTHVi6TbB34dGtFSXZj7OixL6HQEfvPIKE/edit) | Pon aquí tu usuario de GitHub, el enlace a tu repositorio y tu temática |
| [Hito 0](Hito0/) | Plantilla `FICHA.md`, ejemplo y plantilla de bocetos (opcional) |
| [Ejemplos del Hito 0](Hito0/ejemplos/) | Tres ejemplos completos (ficha + bocetos): gimnasio, biblioteca y taller |
| [Reto 1 · Hito 1: tu inicio de sesión](Hito1/Reto1_Hito1_InicioSesion.pdf) | Tu boceto 1 con el diseñador de NetBeans: comprobar usuario y contraseña y abrir la ventana principal (lun 23/11) |
| [Reto 2 · Hito 1: layouts en tu aplicación](Hito1/Reto2_Hito1_Layouts.pdf) | Tu inicio de sesión con BorderLayout, GridLayout y FlowLayout, y tu ventana principal (jue 26/11) |
| [Reto 3 · Hito 2: menú, salir y clase de datos](Hito2/Reto3_Hito2_Menu.pdf) | Barra de menú con «Acerca de», preguntar antes de salir (botón, menú y X) y la clase con los datos de tu ficha (lun 30/11) |
| [Reto 4 · Hito 2: el formulario de alta](Hito2/Reto4_Hito2_Formulario.pdf) | Un `JDialog` modal con un componente para cada tipo de dato, abrirlo desde el menú, validar antes de guardar y añadir el objeto a la lista (jue 3/12) |
| [Reto 5 · la tabla (ya no entra en ningún hito)](Hito2/Reto5_Hito2_Tabla.pdf) | Solo para quien quiera ir más allá. La tabla en la ventana principal llenándose desde la lista, borrar con confirmación y editar con el mismo formulario; buscar, como extra (vie 4/12) |
| [Tarea T8 · Manual de usuario](Manual_usuario/Tarea_T8_Manual_de_usuario.pdf) | Escribe el manual de usuario de tu aplicación en `MANUAL.md` con la [plantilla](Manual_usuario/MANUAL_plantilla.md): capturas, tareas paso a paso, mensajes de error y atajos (lun 14/12) |
| [Prueba cruzada de usabilidad (vie 18/12)](T7_Usabilidad_accesibilidad/Prueba_cruzada_usabilidad_Diapositivas.pdf) | Las 10 heurísticas de Nielsen (qué significan, ejemplos de fallo y dónde mirar), la prueba por parejas con Issues, pull request y revisión, y cómo hacer cada paso en VS Code |
