package faturamento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisitorAtendimentoTest {

    @Test
    void deveExibirConsultaEmTextoEJson() {
        ConsultaMedica consulta = new ConsultaMedica(1, "Cardiologia", 250.0f);
        RelatorioTextoVisitor texto = new RelatorioTextoVisitor();
        RelatorioJsonVisitor json = new RelatorioJsonVisitor();

        assertEquals("ConsultaMedica{codigo=1, especialidade='Cardiologia', valor=250.0}", texto.exibir(consulta));
        assertEquals("{\"tipo\":\"ConsultaMedica\",\"codigo\":1,\"especialidade\":\"Cardiologia\",\"valor\":250.0}", json.exibir(consulta));
    }

    @Test
    void deveExibirExameEmTextoEJson() {
        ExameClinico exame = new ExameClinico(2, "Hemograma", 80.0f);
        RelatorioTextoVisitor texto = new RelatorioTextoVisitor();
        RelatorioJsonVisitor json = new RelatorioJsonVisitor();

        assertEquals("ExameClinico{codigo=2, nomeExame='Hemograma', valor=80.0}", texto.exibir(exame));
        assertEquals("{\"tipo\":\"ExameClinico\",\"codigo\":2,\"nomeExame\":\"Hemograma\",\"valor\":80.0}", json.exibir(exame));
    }

    @Test
    void deveExibirInternacaoEmTextoEJson() {
        Internacao internacao = new Internacao(3, "UTI", 2, 1200.0f);
        RelatorioTextoVisitor texto = new RelatorioTextoVisitor();
        RelatorioJsonVisitor json = new RelatorioJsonVisitor();

        assertEquals("Internacao{codigo=3, setor='UTI', dias=2, valorDiaria=1200.0}", texto.exibir(internacao));
        assertEquals("{\"tipo\":\"Internacao\",\"codigo\":3,\"setor\":\"UTI\",\"dias\":2,\"valorDiaria\":1200.0}", json.exibir(internacao));
    }
}
