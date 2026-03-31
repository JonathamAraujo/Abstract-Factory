package Kits;

import Interfaces.Pagamento;

public class PagamentoNacional implements Pagamento {
    @Override
    public boolean pagar(double valor){
        System.out.println("[NACIONAL] Pagamento Aprovado");
        return true;
    }

}
