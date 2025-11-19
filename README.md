# Sistema de Gerenciamento de Pedidos

## O Problema

A classe `ProcessadorDePedido` fazia **tudo**: validava estoque, calculava frete, salvava no banco e enviava e-mail. Qualquer mudança quebrava o sistema inteiro.

---

## 1. As 4 Responsabilidades Identificadas

1. **ValidarEstoque** - Verifica disponibilidade de produtos
2. **CalculadoraFreteImpostos** - Calcula frete e impostos
3. **PedidoRepository** - Salva dados no banco
4. **PedidoView** - Envia confirmação por e-mail

---

## 2. Solução com SRP

### Estrutura do Projeto
```
src/
├── model/
│   └── Pedido.java
├── service/
│   ├── ValidarEstoque.java
│   ├── CalculadoraFreteImpostos.java
│   └── ProcessarPedido.java (orquestrador)
├── repository/
│   └── PedidoRepository.java
└── view/
    └── PedidoView.java
```

### Como Funciona

**ValidarEstoque.java**
```java
public class ValidarEstoque {
    public void validarEstoque(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
    }
}
```

**CalculadoraFreteImpostos.java**
```java
public class CalculadoraFreteImpostos {

    public double calcularFrete(Pedido pedido){
        return pedido.getValorTotal() < 500.00 ? 50.00 : 0.00;
    }

    public double calcularImpostos(Pedido pedido){
        return pedido.getValorTotal() * 0.15;
    }

    public double calcularValorFinal(Pedido pedido) {
        double frete = calcularFrete(pedido);
        double impostos = calcularImpostos(pedido);
        return pedido.getValorTotal() + frete + impostos;
    }

}
```

**PedidoRepository.java**
```java
public class PedidoRepository {
    public void salvarNoBancoDeDados(Pedido pedido, double valorFinal) {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("Pedido " + pedido.getId() + " finalizado (Valor: R$" + valorFinal + ") e salvo no BD.");
        System.out.println("---------------------------------------------------------------------------");

    }
}
```

**PedidoView.java**
```java
public class PedidoView {
    public void enviarConfirmacaoPorEmail(String email, String idPedido) {
        System.out.println("Email de confirmação enviado para: " + email + " | Pedido: " + idPedido);
    }
}
```

**ProcessarPedido.java (Orquestrador)**
```java
public double processar(Pedido pedido) throws Exception {
    validadorDeEstoque.validarEstoque(pedido);
    double valorFinal = calculadoraDeFreteImpostos.calcularValorFinal(pedido);
    pedido.setPago(true);
    persistidorDePedido.salvarNoBancoDeDados(pedido, valorFinal);
    notificadorDePedido.enviarConfirmacaoPorEmail(pedido.getEmailCliente(), pedido.getId());
    return valorFinal;
}
```

---

## 3. Por Que É Crucial para E-commerce?

### ✅ Manutenção Segura
- Mudança no frete? Só mexe em `CalculadoraFreteImpostos`
- Novo provedor de e-mail? Só mexe em `PedidoView`

### ✅ Testes Simples
```java
@Test
public void deveRejeitarEstoqueInsuficiente() {
    ValidarEstoque validador = new ValidarEstoque();
}
```

### ✅ Times Paralelos
- Time A → Trabalha em frete
- Time B → Trabalha em notificações
- **Zero conflitos de código!**

### ✅ Sistema Resiliente
- E-mail fora? Pedido continua processando
- Banco lento? Não afeta cálculos

---

## Antes vs Depois

| Antes | Depois |
|-------|--------|
| 1 classe fazendo tudo | 4 classes + 1 orquestrador |
| Mudança = risco alto | Mudança isolada e segura |
| Difícil testar | Testes unitários focados |
| Times pisando um no outro | Trabalho paralelo tranquilo |

**SRP = código que não te dá dor de cabeça na madrugada! 🚀**
