package padroescomportamentais.chainofresponsibility;

public class AvaliadorPreparadorFisico extends Avaliador {
    
    public AvaliadorPreparadorFisico(Avaliador superior) {
        listaTestesAprovados.add(TipoTesteFundamentos.getTipoTesteFundamentos());
        setAvaliadorSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Preparador Fisico";
    }
}
