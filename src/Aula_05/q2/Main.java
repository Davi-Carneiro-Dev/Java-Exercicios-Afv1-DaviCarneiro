package Aula_05.q2;

public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente("João");
        Vendedor v1 = new Vendedor("Carlos");

        Pedido p1 = new Pedido(1, c1, v1);
        Pedido p2 = new Pedido(2, c1, v1);

        c1.adicionarPedido(p1);
        c1.adicionarPedido(p2);

        v1.adicionarPedido(p1);
        v1.adicionarPedido(p2);

        p1.exibirPedido();
        p2.exibirPedido();
    }
}