package padroescomportamentais.chainofresponsibility;

public class TipoTesteResistencia implements TipoTeste {
    
    private static TipoTesteResistencia instancia = new TipoTesteResistencia();
    
    private TipoTesteResistencia() {}
    
    public static TipoTesteResistencia getTipoTesteResistencia() {
        return instancia;
    }
}
