package estrutura;

import java.util.List;

public class PedidoService {

    public double calcularTotal(List<Pedido>pedidos){
        return pedidos.stream()
                .filter(Pedido ::isValido)
                .mapToDouble(Pedido::getValor)
                .sum();
    }
    public void validarPedidos(List<Pedido>pedidos){
        for (Pedido p : pedidos){
            if (p.getValor() <= 0){
                p.setValido(false);
            }
        }
    }
    public void aplicarDesconto(List<Pedido>pedidos){
        for (Pedido p : pedidos){
            if (p.getValor() > 100){
                p.setValido(true); // mantém válido.
            }
        }
    }
}
