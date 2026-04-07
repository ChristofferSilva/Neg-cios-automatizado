package estrutura;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[]args){
        List<Pedido> pedidos = Arrays.asList(
                new Pedido("João", 150),
                new Pedido("Maria", -10),
                new Pedido("Carlos", 80)
        );
        PedidoService service = new PedidoService();

        // automação
        service.validarPedidos(pedidos);
        double total = service.calcularTotal(pedidos);

        RelatorioUtil.imprimirRelatorio(pedidos);

        System.out.println("TOTAL: " + total);
    }
}
