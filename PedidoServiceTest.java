package estrutura;

import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

import static org.testng.AssertJUnit.assertEquals;


public class PedidoServiceTest {

    @Test
    void deveCalcularTotalApenasPedidosValidos() {

        Pedido p1 = new Pedido("João", 100);
        Pedido p2 = new Pedido("Maria", -50);

        List<Pedido> pedidos = Arrays.asList(p1, p2);

        PedidoService service = new PedidoService();

        service.validarPedidos(pedidos);

        double total = service.calcularTotal(pedidos);

        assertEquals(100, total);
    }
}
