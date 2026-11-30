# Práctica: Colas en Java (FIFO)

Este repositorio contiene mi práctica sobre la estructura de datos lineal **Cola**, desarrollada en Java. El objetivo del programa es mostrar cómo funciona el principio **FIFO** (*First In, First Out*, es decir, el primero en entrar es el primero en salir) mediante nodos enlazados de forma dinámica.

## Contenido del proyecto

Todo el código está organizado dentro del paquete `practicacolas` y se divide en tres archivos:

* **`Nodo.java`**: Define el nodo genérico (`Nodo<T>`) que guarda el dato y el enlace al siguiente nodo. Tiene sus atributos encapsulados junto con sus constructores, *getters* y *setters*.
* **`Cola.java`**: Contiene la lógica principal de la cola (`Cola<T>`), manejando las referencias al inicio (`frente`) y al final (`finalCola`). Incluye los métodos básicos:
  * `enqueue(T valor)`: Agrega un nuevo elemento al final de la fila.
  * `dequeue()`: Saca y devuelve el elemento que está hasta el frente.
  * `peek()`: Muestra cuál es el elemento del frente sin sacarlo de la cola.
  * `isEmpty()`: Revisa si la cola no tiene elementos.
  * `size()`: Indica cuántos elementos hay actualmente en la cola.
* **`PracticaColas.java`**: Es la clase principal con el método `main`. Aquí simulo una fila de turnos para comprobar que los datos salen exactamente en el mismo orden en que entraron y que el programa controla el error si se intenta sacar algo cuando la cola ya está vacía.

## Cómo ejecutarlo

1. Descarga los tres archivos `.java` y colócalos dentro de un paquete llamado `practicacolas`.
2. Ábrelos en NetBeans (o en tu editor de Java preferido).
3. Ejecuta el archivo `PracticaColas.java` para ver los resultados en la consola.

## Ejemplo de lo que muestra en consola

```text
=== DEMOSTRACIÓN DE COLA (FIFO) ===
¿Cola vacía al iniciar?: true

--- Insertando elementos (enqueue) ---
Encolado: Turno 1 - María | Tamaño: 1
Encolado: Turno 2 - José  | Tamaño: 2
Encolado: Turno 3 - Elena | Tamaño: 3

--- Consultando el frente (peek) ---
Elemento al frente: Turno 1 - María
Tamaño tras peek: 3

--- Extrayendo elementos en orden FIFO (dequeue) ---
Atendido: Turno 1 - María | Restantes: 2
Atendido: Turno 2 - José  | Restantes: 1
Atendido: Turno 3 - Elena | Restantes: 0

--- Validando excepción en cola vacía ---
Excepción controlada: La cola está vacía
