package estrutura;

import java.util.List;

public class RelatorioUtil {
    public static void  imprimirRelatorio(List<Pedido> pedidos){
        System.out.println("CLIENTE | VALOR | STATUS");

        for (Pedido p :pedidos){
            String status = p.isValido() ? "ok" : "INVÁLIDO";

            System.out.println(
                    p.getCliente() + " | " +
                            p.getValor() + " | " +
                            status
            );
        }
    }
}
