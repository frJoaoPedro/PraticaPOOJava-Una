import java.util.HashSet;

public class Exercicio3 {
    public static void main(String[] args) {
        HashSet<String> presentes = new HashSet<>();

        presentes.add("Ana");
        presentes.add("Bruno");
        presentes.add("Ana");       // repetido
        presentes.add("Carlos");
        presentes.add("Bruno");     // repetido
        presentes.add("Diana");
        presentes.add("Carlos");    // repetido

        System.out.println("=== LISTA DE PRESENÇA ===");
        System.out.println("Alunos presentes: " + presentes);
        System.out.println("Total de alunos presentes: " + presentes.size());
    }
}
