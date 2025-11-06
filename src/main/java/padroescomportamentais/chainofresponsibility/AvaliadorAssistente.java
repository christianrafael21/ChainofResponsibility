package padroescomportamentais.chainofresponsibility;

public class AvaliadorAssistente extends Avaliador {
    
    public AvaliadorAssistente(Avaliador superior) {
        listaTestesAprovados.add(TipoTesteResistencia.getTipoTesteResistencia());
        setAvaliadorSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Assistente";
    }

}
