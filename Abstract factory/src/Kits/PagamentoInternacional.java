package Kits;

import Interfaces.Pagamento;

public class PagamentoInternacional implements Pagamento {
    @Override
    public boolean pagar(double valor){
        System.out.println("[INTERNACIONAL] Pagamento Aprovado");
        return true;
    }
}
