package service;

import model.Pedido;

public class ValidarEstoque {
    public void validarEstoque(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
    }
}
