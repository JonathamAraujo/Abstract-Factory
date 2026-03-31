package FabricasConcretas;

import Interfaces.FornecedorFactory;
import Interfaces.Frete;
import Interfaces.NotaFiscal;
import Interfaces.Pagamento;
import Kits.FreteNacional;
import Kits.NotaFiscalNacional;
import Kits.PagamentoNacional;

public class FornecedorNacionalFactory implements FornecedorFactory {
    @Override
    public Pagamento criarPagamento(){
        return new PagamentoNacional();
    }
    @Override
    public Frete criarFrete(){
        return new FreteNacional();
    }
    @Override
    public NotaFiscal criarNotaFiscal(){
        return new NotaFiscalNacional();
    }

}
