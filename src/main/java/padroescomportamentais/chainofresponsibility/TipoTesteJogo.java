package padroescomportamentais.chainofresponsibility;

public class TipoTesteJogo implements TipoTeste {
    
    private static TipoTesteJogo instancia = new TipoTesteJogo();
    
    private TipoTesteJogo() {}
    
    public static TipoTesteJogo getTipoTesteJogo() {
        return instancia;
    }
}
