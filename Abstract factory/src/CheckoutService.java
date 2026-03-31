import Interfaces.FornecedorFactory;
import Interfaces.Frete;
import Interfaces.NotaFiscal;
import Interfaces.Pagamento;

public class CheckoutService {
    private final Pagamento pagamento;
    private final Frete frete;
    private final NotaFiscal notaFiscal;
    public CheckoutService(FornecedorFactory factory) {
        this.pagamento = factory.criarPagamento();
        this.frete = factory.criarFrete();
        this.notaFiscal = factory.criarNotaFiscal();
    }
    public void finalizarCompra(String pedidoId, double valorProdutos, double pesoKg, String cepDestino){
        double freteFinal=this.frete.calcularFrete(pesoKg,cepDestino);
        double total=freteFinal+valorProdutos;
        System.out.println("==Checkout pedido " + pedidoId + "==");
        System.out.println("Frete Calculado: " + freteFinal);
        System.out.println("Total: " + total);
        pagamento.pagar(total);
        System.out.println("NF gerada: " + notaFiscal.emitir(pedidoId,valorProdutos));
        System.out.println("Compra Finalizada");


    }

}
