package padroescomportamentais.chainofresponsibility;

public class TipoTestePsicologico implements TipoTeste {
    
    private static TipoTestePsicologico instancia = new TipoTestePsicologico();
    
    private TipoTestePsicologico() {}
    
    public static TipoTestePsicologico getTipoTestePsicologico() {
        return instancia;
    }
}
