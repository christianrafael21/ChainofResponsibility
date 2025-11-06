package padroescomportamentais.chainofresponsibility;

public class AvaliadorTecnicoAuxiliar extends Avaliador {
    
    public AvaliadorTecnicoAuxiliar(Avaliador superior) {
        listaTestesAprovados.add(TipoTesteTatico.getTipoTesteTatico());
        setAvaliadorSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Tecnico Auxiliar";
    }
}
