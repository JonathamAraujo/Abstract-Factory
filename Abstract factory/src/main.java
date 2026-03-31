import FabricasConcretas.FornecedorInternacionalFactory;
import FabricasConcretas.FornecedorNacionalFactory;
import Interfaces.FornecedorFactory;

public class main {
    public static void main(String[] args) {
        FornecedorFactory fnF= new FornecedorNacionalFactory();
        FornecedorFactory fnI= new FornecedorInternacionalFactory();

        CheckoutService csN= new CheckoutService(fnF);
        csN.finalizarCompra("3",27.50,50.0,"lllay-llay");
        CheckoutService csI= new CheckoutService(fnI);
        csI.finalizarCompra("7",43.75,75.0,"Quillota");


    }
}
