package estrutura;

public class Pedido {
    private  String cliente;
    private double valor;
    private boolean valido;

    public Pedido (String cliente, double valor){
        this.cliente = cliente;
        this.valor = valor;
        this.valido = true;

    }

    public String getCliente(){return cliente;}
    public double getValor(){return valor;}
    public boolean isValido(){return valido;}

    public  void setValido(boolean valido){
        this.valido =valido;
    }

}
