import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio6 {
    static ArrayList<Livro> biblioteca = new ArrayList<>();
    static int proximoCodigo = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Adicionar alguns livros iniciais para demo
        biblioteca.add(new Livro(proximoCodigo++, "Dom Casmurro", "Machado de Assis"));
        biblioteca.add(new Livro(proximoCodigo++, "O Alquimista", "Paulo Coelho"));

        int opcao;
        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt(); sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> listarLivros();
                case 3 -> emprestarLivro();
                case 4 -> devolverLivro();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    static void cadastrarLivro() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        biblioteca.add(new Livro(proximoCodigo++, titulo, autor));
        System.out.println("Livro cadastrado com sucesso!");
    }

    static void listarLivros() {
        if (biblioteca.isEmpty()) { System.out.println("Nenhum livro cadastrado."); return; }
        System.out.println("\n--- Livros ---");
        for (Livro l : biblioteca) System.out.println(l);
    }

    static void emprestarLivro() {
        System.out.print("Código do livro: ");
        int cod = sc.nextInt(); sc.nextLine();
        for (Livro l : biblioteca) {
            if (l.getCodigo() == cod) {
                if (l.isDisponivel()) {
                    l.setDisponivel(false);
                    System.out.println("Livro emprestado: " + l.getTitulo());
                } else {
                    System.out.println("Livro já está emprestado!");
                }
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }

    static void devolverLivro() {
        System.out.print("Código do livro: ");
        int cod = sc.nextInt(); sc.nextLine();
        for (Livro l : biblioteca) {
            if (l.getCodigo() == cod) {
                if (!l.isDisponivel()) {
                    l.setDisponivel(true);
                    System.out.println("Livro devolvido: " + l.getTitulo());
                } else {
                    System.out.println("Livro já estava disponível.");
                }
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }
}
