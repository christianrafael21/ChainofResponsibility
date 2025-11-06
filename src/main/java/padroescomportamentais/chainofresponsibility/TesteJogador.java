package padroescomportamentais.chainofresponsibility;

public class TesteJogador {

    private TipoTeste tipoTeste;

    public TesteJogador(TipoTeste tipoTeste) {
        this.tipoTeste = tipoTeste;
    }
    
    public TipoTeste getTipoTeste() {
        return tipoTeste;
    }

    public void setTipoTeste(TipoTeste tipoTeste) {
        this.tipoTeste = tipoTeste;
    }
    
}
