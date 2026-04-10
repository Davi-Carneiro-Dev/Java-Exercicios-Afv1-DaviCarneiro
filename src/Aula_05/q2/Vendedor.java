package Aula_05.q2;

import java.util.ArrayList;

public class Vendedor {
    private String nome;
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public Vendedor(String nome) {
        this.nome = nome;
    }

    public void adicionarPedido(Pedido p) {
        pedidos.add(p);
    }

    public String getNome() {
        return nome;
    }
}
