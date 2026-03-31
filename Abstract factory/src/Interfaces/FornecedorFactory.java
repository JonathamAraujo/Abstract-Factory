package Interfaces;

public interface FornecedorFactory {
    Pagamento criarPagamento();
    NotaFiscal criarNotaFiscal();
    Frete criarFrete();
}
