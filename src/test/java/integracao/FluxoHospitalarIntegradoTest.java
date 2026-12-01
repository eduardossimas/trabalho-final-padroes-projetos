package integracao;

import atendimento.*;
import exame.ExameLaboratorial;
import faturamento.*;
import hospital.*;
import monitoramento.*;
import org.junit.jupiter.api.Test;
import paciente.*;
import prontuario.*;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class FluxoHospitalarIntegradoTest {

    @Test
    void deveExecutarJornadaCompletaComTodosOs18Padroes() {
        // 1. Singleton (ControleHospitalar) + 2. Composite (Hospital)
        ControleHospitalar controle = ControleHospitalar.getInstance();
        controle.setNomeHospital("Hospital Universitário");
        controle.setLeitosTotais(50);
        controle.setLeitosOcupados(10);

        Departamento deptUTI = new Departamento("Bloco Crítico");
        deptUTI.addElemento(new Setor("UTI Adulto", 15));
        Hospital hospital = new Hospital();
        hospital.setEstrutura(deptUTI);
        assertTrue(hospital.getEstrutura().contains("UTI Adulto"));

        // 3. Builder (Paciente) + 4. State + 5. Memento + 6. Observer + 7. Iterator
        Paciente paciente = new PacienteBuilder()
                .setCpf("999.888.777-66")
                .setNome("Roberto Mendes")
                .setTipoSanguineo("B+")
                .setPlanoSaude("Unimed")
                .build();

        Medico medicoResponsavel = new Medico("Dr. Henrique", "CRM-5544");
        medicoResponsavel.acompanharPaciente(paciente);

        assertTrue(paciente.internar());
        assertTrue(controle.ocuparLeito());
        assertEquals(39, controle.getLeitosDisponiveis());

        assertTrue(paciente.agravar());
        assertEquals("Dr. Henrique, atualização no Paciente{nome='Roberto Mendes', estado='Instável'}",
                medicoResponsavel.getUltimaNotificacao());

        CadastroPacientes cadastro = new CadastroPacientes(paciente);
        assertEquals(1, CensoHospitalar.contarPacientesInstaveis(cadastro));
        assertEquals(1, CensoHospitalar.contarTotalPacientes(cadastro));

        // 8. Abstract Factory + 9. Proxy (Prontuario)
        AberturaProntuario abertura = new AberturaProntuario(new FabricaCirurgica());
        assertEquals("Prontuário Cirúrgico", abertura.emitirProntuario());

        BancoProntuarios.addProntuario(new ProntuarioReal(100, paciente.getNome(), paciente.getTipoSanguineo(),
                "Apendicite aguda", "Cirurgia imediata"));
        IProntuario prontuarioProxy = new ProntuarioProxy(100);
        ProfissionalSaude cirurgiao = new ProfissionalSaude("Dr. Henrique", true);
        assertEquals(Arrays.asList("Apendicite aguda", "Cirurgia imediata"),
                prontuarioProxy.obterDadosSigilosos(cirurgiao));

        // 10. Factory Method + 11. Decorator + 12. Template Method + 13. Chain of Responsibility
        IServicoAtendimento servico = ServicoAtendimentoFactory.obterServico("Cirurgia");
        assertEquals("Cirurgia efetivada", servico.executar());

        IAtendimento atendimento = new AdicionalUTI(new AdicionalPrioritario(new AtendimentoBase(1000.0f)));
        assertEquals(1725.0f, atendimento.getValor(), 0.01f);

        ProcessamentoEmergencia triagem = new ProcessamentoEmergencia();
        triagem.setCodigo(100);
        triagem.setNomePaciente(paciente.getNome());
        triagem.setPressaoSistolica(150.0f);
        triagem.setTemperatura(38.5f);
        assertEquals("AtendimentoEmergencia{codigo=100, paciente='Roberto Mendes', prioridade=Crítica}",
                triagem.getInfo());

        FuncionarioDiretorClinico diretor = new FuncionarioDiretorClinico(null);
        FuncionarioMedico funcMedico = new FuncionarioMedico(diretor);
        FuncionarioEnfermagem enfermagem = new FuncionarioEnfermagem(funcMedico);
        FuncionarioRecepcao recepcao = new FuncionarioRecepcao(enfermagem);
        assertEquals("Diretor Clínico",
                recepcao.atenderSolicitacao(new SolicitacaoHospitalar(TipoSolicitacaoCirurgia.getTipoSolicitacaoCirurgia())));

        // 14. Adapter (Exame) + 15. Bridge (Monitoramento)
        ExameLaboratorial exame = new ExameLaboratorial();
        exame.setResultado("Crítico");
        assertEquals(9.5f, exame.getValorNumerico(), 0.01f);

        MonitoramentoCardiaco monitoramento = new MonitoramentoCardiaco(200.0f);
        monitoramento.setDispositivo(new Telemetria());
        assertEquals(240.0f, monitoramento.calcularCusto(), 0.01f);

        // Estabilização + 16. Facade (Alta) + Memento check
        assertTrue(paciente.estabilizar());
        assertTrue(paciente.verificarLiberacaoAlta());
        assertTrue(paciente.darAlta());
        assertTrue(controle.liberarLeito());
        assertEquals(5, paciente.getEstados().size());

        // 17. Strategy (Faturamento) + 18. Visitor (Relatórios)
        ContaPaciente conta = new ContaPaciente();
        conta.cobrarConvenio(atendimento.getValor(), monitoramento.calcularCusto());
        assertEquals(589.5f, conta.getValorFinal(), 0.01f);

        Internacao internacao = new Internacao(100, "UTI Adulto", 2, 1200.0f);
        RelatorioTextoVisitor relTexto = new RelatorioTextoVisitor();
        RelatorioJsonVisitor relJson = new RelatorioJsonVisitor();
        assertTrue(relTexto.exibir(internacao).contains("UTI Adulto"));
        assertTrue(relJson.exibir(internacao).contains("\"setor\":\"UTI Adulto\""));
    }
}
