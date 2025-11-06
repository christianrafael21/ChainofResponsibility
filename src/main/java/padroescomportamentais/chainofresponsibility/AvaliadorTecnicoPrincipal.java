package padroescomportamentais.chainofresponsibility;

public class AvaliadorTecnicoPrincipal extends Avaliador {
    
    public AvaliadorTecnicoPrincipal(Avaliador superior) {
        listaTestesAprovados.add(TipoTesteJogo.getTipoTesteJogo());
        setAvaliadorSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Tecnico Principal";
    }
}
