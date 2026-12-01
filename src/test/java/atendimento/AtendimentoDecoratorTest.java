package atendimento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AtendimentoDecoratorTest {

    @Test
    void deveRetornarValorEEstruturaAtendimentoBase() {
        IAtendimento atendimento = new AtendimentoBase(100.0f);
        assertEquals(100.0f, atendimento.getValor(), 0.01f);
        assertEquals("Atendimento Básico", atendimento.getEstrutura());
    }

    @Test
    void deveRetornarValorEEstruturaComPrioritarioEUTI() {
        IAtendimento atendimento = new AdicionalUTI(new AdicionalPrioritario(new AtendimentoBase(100.0f)));
        assertEquals(172.5f, atendimento.getValor(), 0.01f);
        assertEquals("Atendimento Básico/Prioritário/UTI", atendimento.getEstrutura());
    }

    @Test
    void deveRetornarValorEEstruturaComTodosAdicionais() {
        IAtendimento atendimento = new AdicionalAcompanhamento(
                new AdicionalUTI(new AdicionalPrioritario(new AtendimentoBase(100.0f))));
        assertEquals(189.75f, atendimento.getValor(), 0.01f);
        assertEquals("Atendimento Básico/Prioritário/UTI/Acompanhamento", atendimento.getEstrutura());
    }
}
