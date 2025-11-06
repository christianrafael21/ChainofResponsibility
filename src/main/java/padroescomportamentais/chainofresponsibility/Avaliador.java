package padroescomportamentais.chainofresponsibility;

import java.util.ArrayList;

public abstract class Avaliador {

    protected ArrayList listaTestesAprovados = new ArrayList();
    private Avaliador avaliadorSuperior;

    public Avaliador getAvaliadorSuperior() {
        return avaliadorSuperior;
    }

    public void setAvaliadorSuperior(Avaliador avaliadorSuperior) {
        this.avaliadorSuperior = avaliadorSuperior;
    }
    
    public abstract String getDescricaoCargo();
    
    public String aprovarTeste(TesteJogador teste) {
        if (listaTestesAprovados.contains(teste.getTipoTeste())) {
            return getDescricaoCargo();
        }
        else {
            if (avaliadorSuperior != null) {
                return avaliadorSuperior.aprovarTeste(teste);
            }
            else 
            {
                return "Sem aprovação";
            }
        }        
    }
}
