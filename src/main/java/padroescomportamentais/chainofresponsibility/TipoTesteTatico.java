package padroescomportamentais.chainofresponsibility;

public class TipoTesteTatico implements TipoTeste {
    
    private static TipoTesteTatico instancia = new TipoTesteTatico();
    
    private TipoTesteTatico() {}
    
    public static TipoTesteTatico getTipoTesteTatico() {
        return instancia;
    }
}
