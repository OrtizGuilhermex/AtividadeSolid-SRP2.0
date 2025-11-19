package repository;

import model.Pedido;

public class PedidoRepository {

    public void salvarNoBancoDeDados(Pedido pedido, double valorFinal) {
    // Esta classe mudará se trocarmos de MySQL para NoSQL.
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("Pedido " + pedido.getId() + " finalizado (Valor: R$" + valorFinal + ") e salvo no BD.");
        System.out.println("---------------------------------------------------------------------------");

    }
}
