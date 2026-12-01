package exame;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExameLaboratorialTest {

    @Test
    void deveRetornarClassificacaoCriticaEValorNumerico() {
        ExameLaboratorial exame = new ExameLaboratorial();
        exame.setResultado("Crítico");

        assertEquals("Crítico", exame.getResultado());
        assertEquals(9.5f, exame.getValorNumerico(), 0.01f);
    }

    @Test
    void deveRetornarClassificacaoAlteradaEValorNumerico() {
        ExameLaboratorial exame = new ExameLaboratorial();
        exame.setResultado("Alterado");

        assertEquals("Alterado", exame.getResultado());
        assertEquals(7.5f, exame.getValorNumerico(), 0.01f);
    }

    @Test
    void deveRetornarClassificacaoNormalEValorNumerico() {
        ExameLaboratorial exame = new ExameLaboratorial();
        exame.setResultado("Normal");

        assertEquals("Normal", exame.getResultado());
        assertEquals(5.0f, exame.getValorNumerico(), 0.01f);
    }
}
