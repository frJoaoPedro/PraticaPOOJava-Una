import java.util.ArrayList;

public class Exercicio1 {
    public static void main(String[] args) {
        ArrayList<String> listaDeCCompras = new ArrayList<>();

        listaDeCCompras.add("Arroz");
        listaDeCCompras.add("Feijão");
        listaDeCCompras.add("Macarrão");
        listaDeCCompras.add("Leite");
        listaDeCCompras.add("Pão");

        System.out.println("=== LISTA DE COMPRAS ===");
        for (String produto : listaDeCCompras) {
            System.out.println("- " + produto);
        }
        System.out.println("Total de produtos: " + listaDeCCompras.size());
    }
}
