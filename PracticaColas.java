package practicacolas;

public class PracticaColas {

    public static void main(String[] args) {
        Cola<String> colaTurnos = new Cola<>();

        System.out.println("=== DEMOSTRACIÓN DE COLA (FIFO) ===");
        System.out.println("¿Cola vacía al iniciar?: " + colaTurnos.isEmpty());

        System.out.println("\n--- Insertando elementos (enqueue) ---");
        colaTurnos.enqueue("Turno 1 - María");
        System.out.println("Encolado: Turno 1 - María | Tamaño: " + colaTurnos.size());

        colaTurnos.enqueue("Turno 2 - José");
        System.out.println("Encolado: Turno 2 - José  | Tamaño: " + colaTurnos.size());

        colaTurnos.enqueue("Turno 3 - Elena");
        System.out.println("Encolado: Turno 3 - Elena | Tamaño: " + colaTurnos.size());

        System.out.println("\n--- Consultando el frente (peek) ---");
        System.out.println("Elemento al frente: " + colaTurnos.peek());
        System.out.println("Tamaño tras peek: " + colaTurnos.size());

        System.out.println("\n--- Extrayendo elementos en orden FIFO (dequeue) ---");
        while (!colaTurnos.isEmpty()) {
            System.out.println("Atendido: " + colaTurnos.dequeue() + " | Restantes: " + colaTurnos.size());
        }

        System.out.println("\n--- Validando excepción en cola vacía ---");
        try {
            colaTurnos.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Excepción controlada: " + e.getMessage());
        }
    }
}