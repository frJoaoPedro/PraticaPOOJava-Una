import java.util.ArrayList;

public class Exercicio2 {
    public static void main(String[] args) {
        ArrayList<Double> notas = new ArrayList<>();

        notas.add(8.5);
        notas.add(6.0);
        notas.add(9.0);
        notas.add(7.5);

        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        double media = soma / notas.size();

        System.out.println("=== MÉDIAS DA TURMA ===");
        System.out.println("Notas: " + notas);
        System.out.printf("Média: %.2f%n", media);
        if (media >= 7) {
            System.out.println("✔ Turma APROVADA! Média maior ou igual a 7.");
        } else {
            System.out.println("✘ Turma REPROVADA. Média menor que 7.");
        }
    }
}
