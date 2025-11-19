package service;


import model.Pedido;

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
