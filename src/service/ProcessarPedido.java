package service;

import model.Pedido;
import repository.PedidoRepository;
import view.PedidoView;

public class ProcessarPedido {

    private ValidarEstoque validadorDeEstoque;
    private CalculadoraFreteImpostos calculadoraDeFreteEImpostos;
    private PedidoRepository persistidorDePedido;
    private PedidoView notificadorDePedido;

    public ProcessarPedido() {
        this.validadorDeEstoque = new ValidarEstoque();
        this.calculadoraDeFreteEImpostos = new CalculadoraFreteImpostos();
        this.persistidorDePedido = new PedidoRepository();
        this.notificadorDePedido = new PedidoView();
    }

    public double processar(Pedido pedido) throws Exception {
        // Responsabilidade 1: Validação de Estoque
        validadorDeEstoque.validarEstoque(pedido);

        // Responsabilidade 2: Cálculo de Frete e Impostos
        double valorFinal = calculadoraDeFreteEImpostos.calcularValorFinal(pedido);

        // Simulação de pagamento e atualização de status
        pedido.setPago(true);

        // Responsabilidade 3: Persistência no Banco de Dados
        persistidorDePedido.salvarNoBancoDeDados(pedido, valorFinal);

        // Responsabilidade 4: Notificação por E-mail
        notificadorDePedido.enviarConfirmacaoPorEmail(pedido.getEmailCliente(), pedido.getId());

        return valorFinal;
    }
}
