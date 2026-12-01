package atendimento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProcessamentoAtendimentoTest {

    @Test
    void deveRetornarInfoAtendimentoRotinaNormal() {
        ProcessamentoRotina proc = new ProcessamentoRotina();
        proc.setCodigo(1);
        proc.setNomePaciente("Carlos");
        proc.setPressaoSistolica(120.0f);
        proc.setTemperatura(36.5f);

        assertEquals("Atendimento{codigo=1, paciente='Carlos', prioridade=Normal}", proc.getInfo());
    }

    @Test
    void deveRetornarInfoAtendimentoEmergenciaCritica() {
        ProcessamentoEmergencia proc = new ProcessamentoEmergencia();
        proc.setCodigo(2);
        proc.setNomePaciente("Beatriz");
        proc.setPressaoSistolica(140.0f);
        proc.setTemperatura(38.0f);

        assertEquals("AtendimentoEmergencia{codigo=2, paciente='Beatriz', prioridade=Crítica}", proc.getInfo());
    }
}
