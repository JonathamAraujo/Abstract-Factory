package FabricasConcretas;

import Interfaces.FornecedorFactory;
import Interfaces.Frete;
import Interfaces.NotaFiscal;
import Interfaces.Pagamento;
import Kits.FreteInternacional;
import Kits.NotaFiscalInternacional;
import Kits.PagamentoInternacional;

public class FornecedorInternacionalFactory implements FornecedorFactory {
    @Override
    public Pagamento criarPagamento() {
        return new PagamentoInternacional();
    }
    @Override
    public Frete criarFrete(){
        return new FreteInternacional();
    }
    @Override
    public NotaFiscal criarNotaFiscal(){
        return new NotaFiscalInternacional();

    }

}
