import model.Pedido;
import repository.PedidoRepository;
import service.PedidoService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PedidoRepository pedidoRepository = new PedidoRepository();

        PedidoService processador = new PedidoService(pedidoRepository);
        Pedido pedido1 = new Pedido("PED-123", 600.00, 5, "cliente@email.com");
        try {
            double total = processador.processar(pedido1);
            System.out.println("Resultado final: Pedido processado com sucesso! Total: R$" +
                    total);
        } catch (Exception e) {
            System.out.println("Erro ao processar pedido: " + e.getMessage());
        }
    }
}
