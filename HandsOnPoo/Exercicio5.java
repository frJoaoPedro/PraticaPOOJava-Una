import java.util.LinkedList;
import java.util.Queue;

public class Exercicio5 {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();

        // Adicionar 5 clientes
        fila.add("Cliente 1 - Maria");
        fila.add("Cliente 2 - João");
        fila.add("Cliente 3 - Ana");
        fila.add("Cliente 4 - Pedro");
        fila.add("Cliente 5 - Lucas");

        System.out.println("=== FILA DE ATENDIMENTO ===");
        System.out.println("Fila inicial: " + fila);
        System.out.println("Próximo a ser atendido: " + fila.peek());

        // Atender 2 clientes
        System.out.println("\nAtendendo clientes...");
        System.out.println("Atendido: " + fila.poll());
        System.out.println("Atendido: " + fila.poll());

        System.out.println("\nFila atualizada: " + fila);
        System.out.println("Clientes restantes na fila: " + fila.size());
    }
}
