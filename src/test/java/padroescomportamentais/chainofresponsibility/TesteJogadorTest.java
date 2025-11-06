package padroescomportamentais.chainofresponsibility;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TesteJogadorTest {

    AvaliadorTecnicoPrincipal tecnicoPrincipal;
    AvaliadorTecnicoAuxiliar tecnicoAuxiliar;
    AvaliadorPreparadorFisico preparadorFisico;
    AvaliadorAssistente assistente;

    @BeforeEach
    void setUp() {
        tecnicoPrincipal = new AvaliadorTecnicoPrincipal(null);
        tecnicoAuxiliar = new AvaliadorTecnicoAuxiliar(tecnicoPrincipal);
        preparadorFisico = new AvaliadorPreparadorFisico(tecnicoAuxiliar);
        assistente = new AvaliadorAssistente(preparadorFisico);
    }

    @Test
    void deveRetornarAssistenteParaAprovarTesteResistencia() {
        assertEquals("Assistente", assistente.aprovarTeste(new TesteJogador(TipoTesteResistencia.getTipoTesteResistencia())));
    }

    @Test
    void deveRetornarPreparadorFisicoParaAprovarTesteFundamentos() {
        assertEquals("Preparador Fisico", assistente.aprovarTeste(new TesteJogador(TipoTesteFundamentos.getTipoTesteFundamentos())));
    }

    @Test
    void deveRetornarTecnicoAuxiliarParaAprovarTesteTatico() {
        assertEquals("Tecnico Auxiliar", assistente.aprovarTeste(new TesteJogador(TipoTesteTatico.getTipoTesteTatico())));
    }

    @Test
    void deveRetornarTecnicoPrincipalParaAprovarTesteJogo() {
        assertEquals("Tecnico Principal", assistente.aprovarTeste(new TesteJogador(TipoTesteJogo.getTipoTesteJogo())));
    }

    @Test
    void deveRetornarSemAprovacaoParaAprovarTestePsicologico() {
        assertEquals("Sem aprovação", assistente.aprovarTeste(new TesteJogador(TipoTestePsicologico.getTipoTestePsicologico())));
    }

}
