package padroescomportamentais.chainofresponsibility;

public class TipoTesteFundamentos implements TipoTeste {
    
    private static TipoTesteFundamentos instancia = new TipoTesteFundamentos();
    
    private TipoTesteFundamentos() {}
    
    public static TipoTesteFundamentos getTipoTesteFundamentos() {
        return instancia;
    }
}
