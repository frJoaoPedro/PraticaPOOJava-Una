import java.util.HashMap;
import java.util.Scanner;

public class Exercicio7 {
    static HashMap<Integer, Pedido> pedidos = new HashMap<>();
    static int proximoNumero = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Pedidos iniciais para demo
        pedidos.put(proximoNumero, new Pedido(proximoNumero++, "Maria", "X-Burguer", 22.50));
        pedidos.put(proximoNumero, new Pedido(proximoNumero++, "João", "Batata Frita", 12.00));

        int opcao;
        do {
            System.out.println("\n=== LANCHONETE ===");
            System.out.println("1 - Cadastrar pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Atualizar status");
            System.out.println("4 - Buscar pedido pelo número");
            System.out.println("5 - Mostrar valor total");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt(); sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrarPedido();
                case 2 -> listarPedidos();
                case 3 -> atualizarStatus();
                case 4 -> buscarPedido();
                case 5 -> totalPedidos();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    static void cadastrarPedido() {
        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine();
        System.out.print("Item pedido: ");
        String item = sc.nextLine();
        System.out.print("Valor: R$ ");
        double valor = sc.nextDouble(); sc.nextLine();

        Pedido p = new Pedido(proximoNumero, nome, item, valor);
        pedidos.put(proximoNumero++, p);
        System.out.println("Pedido #" + (proximoNumero - 1) + " cadastrado!");
    }

    static void listarPedidos() {
        if (pedidos.isEmpty()) { System.out.println("Nenhum pedido."); return; }
        System.out.println("\n--- Pedidos ---");
        for (Pedido p : pedidos.values()) System.out.println(p);
    }

    static void atualizarStatus() {
        System.out.print("Número do pedido: ");
        int num = sc.nextInt(); sc.nextLine();
        Pedido p = pedidos.get(num);
        if (p == null) { System.out.println("Pedido não encontrado."); return; }

        System.out.println("Status atual: " + p);
        System.out.println("1 - PENDENTE  2 - PREPARANDO  3 - FINALIZADO");
        System.out.print("Novo status: ");
        int s = sc.nextInt(); sc.nextLine();
        String[] statuses = {"PENDENTE", "PREPARANDO", "FINALIZADO"};
        if (s >= 1 && s <= 3) {
            p.setStatus(statuses[s - 1]);
            System.out.println("Status atualizado para: " + statuses[s - 1]);
        } else {
            System.out.println("Opção inválida.");
        }
    }

    static void buscarPedido() {
        System.out.print("Número do pedido: ");
        int num = sc.nextInt(); sc.nextLine();
        Pedido p = pedidos.get(num);
        System.out.println(p != null ? p : "Pedido não encontrado.");
    }

    static void totalPedidos() {
        double total = pedidos.values().stream().mapToDouble(Pedido::getValor).sum();
        System.out.printf("Valor total de todos os pedidos: R$ %.2f%n", total);
    }
}
