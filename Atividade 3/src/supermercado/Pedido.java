package supermercado;

public class Pedido  {
    private int numeroPedido;
    private CarrinhoDeCompras carrinho;
    private Cliente cliente;
    
    public int getNumeroPedido() {
        return this.numeroPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
   
        public void fecharPedido() {
        System.out.println("Numero do pedido: " + numeroPedido);
        System.out.println("Cliente: " + cliente);
        System.out.println("Total do pedido: " + this.carrinho.calcularTotal());
        System.out.println("=====================================");
    }
    
    public CarrinhoDeCompras getCarrinho() {
        return carrinho;
    }

    public void setCarrinho(CarrinhoDeCompras carrinho) {
        this.carrinho = carrinho;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }    
        
}