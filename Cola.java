package practicacolas;

public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamano;

    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamano = 0;
    }

    public void enqueue(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (isEmpty()) {
            this.frente = nuevo;
        } else {
            this.finalCola.setSiguiente(nuevo);
        }
        this.finalCola = nuevo;
        this.tamano++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T valor = this.frente.getDato();
        this.frente = this.frente.getSiguiente();
        if (this.frente == null) {
            this.finalCola = null;
        }
        this.tamano--;
        return valor;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return this.frente.getDato();
    }

    public boolean isEmpty() {
        return this.frente == null;
    }

    public int size() {
        return this.tamano;
    }
}