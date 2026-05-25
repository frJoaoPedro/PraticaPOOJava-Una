import java.util.HashMap;
import java.util.Map;

public class Exercicio4 {
    public static void main(String[] args) {
        HashMap<Integer, String> alunos = new HashMap<>();

        // Cadastrar alunos
        alunos.put(1001, "Alice");
        alunos.put(1002, "Bruno");
        alunos.put(1003, "Carla");
        alunos.put(1004, "Diego");

        // Buscar aluno
        int matriculaBusca = 1002;
        System.out.println("=== SISTEMA DE ALUNOS ===");
        System.out.println("Buscando matrícula " + matriculaBusca + ": " + alunos.get(matriculaBusca));

        // Remover aluno
        int matriculaRemover = 1003;
        alunos.remove(matriculaRemover);
        System.out.println("Aluno de matrícula " + matriculaRemover + " removido.");

        // Listar todos
        System.out.println("\nAlunos cadastrados:");
        for (Map.Entry<Integer, String> entry : alunos.entrySet()) {
            System.out.println("  Matrícula " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
