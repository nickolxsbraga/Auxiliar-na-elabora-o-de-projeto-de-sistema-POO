package supermercado;

public class Supermercado {

// Teste da aplicação 
public static void main(String[] args) {

// C riando carrinhos de compras
CarrinhoDeCompras carrinhoCompras = new CarrinhoDeCompras();
        carrinhoCompras.adicionarProduto("Arroz", 1, 3.99);
        carrinhoCompras.adicionarProduto("Filé de frango sassami", 2, 21.99);
        
        carrinhoCompras.calcularTotal();

// Criando pedido de compra
Pedido pedido = new Pedido();
        pedido.setNumeroPedido(1);
        pedido.setCarrinho(carrinhoCompras);
        
        pedido.fecharPedido();

    }

}