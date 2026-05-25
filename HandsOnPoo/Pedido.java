public class Pedido {
    private int numero;
    private String nomeCliente;
    private String item;
    private double valor;
    private String status;

    public Pedido(int numero, String nomeCliente, String item, double valor) {
        this.numero = numero;
        this.nomeCliente = nomeCliente;
        this.item = item;
        this.valor = valor;
        this.status = "PENDENTE";
    }

    public int getNumero() { return numero; }
    public double getValor() { return valor; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Pedido #%d | Cliente: %s | Item: %s | R$ %.2f | Status: %s",
            numero, nomeCliente, item, valor, status);
    }
}
