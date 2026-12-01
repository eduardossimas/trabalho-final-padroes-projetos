package atendimento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoAtendimentoFactoryTest {

    @Test
    void deveExecutarECancelarServicoConsulta() {
        IServicoAtendimento servico = ServicoAtendimentoFactory.obterServico("Consulta");
        assertEquals("Consulta efetivada", servico.executar());
        assertEquals("Consulta cancelada", servico.cancelar());
    }

    @Test
    void deveExecutarServicoEmergenciaECirurgia() {
        assertEquals("Atendimento de emergência efetivado",
                ServicoAtendimentoFactory.obterServico("Emergencia").executar());
        assertEquals("Cirurgia efetivada",
                ServicoAtendimentoFactory.obterServico("Cirurgia").executar());
    }

    @Test
    void deveRetornarExcecaoParaServicoInexistente() {
        try {
            ServicoAtendimentoFactory.obterServico("Inexistente");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Serviço inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaServicoInvalido() {
        try {
            ServicoAtendimentoFactory.obterServico("InternacaoInvalida");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Serviço inválido", e.getMessage());
        }
    }
}
