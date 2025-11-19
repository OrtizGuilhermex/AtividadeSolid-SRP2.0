package service;

import model.Pedido;
import repository.PedidoRepository;

public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public double processar(Pedido pedido) throws Exception {
// 1. Lógica de Validação de Estoque (RESPONSABILIDADE 1)
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
// 2. Lógica de Cálculo de Frete e Impostos (RESPONSABILIDADE 2)
        double frete = 0.0;
        if (pedido.getValorTotal() < 500.00) {
            frete = 50.00;
        } else {
            frete = 0.0; // Frete grátis
        }
        double impostos = pedido.getValorTotal() * 0.15; // 15% de imposto fixo
        double valorFinal = pedido.getValorTotal() + frete + impostos;
// Simulação de pagamento e atualização de status
        pedido.setPago(true);
// 3. Lógica de Persistência (RESPONSABILIDADE 3)
        pedidoRepository.salvarNoBancoDeDados(pedido, valorFinal);

        return valorFinal;
    }

}
