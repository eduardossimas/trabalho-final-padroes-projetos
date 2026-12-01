package atendimento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolicitacaoHospitalarTest {

    private FuncionarioRecepcao recepcao;

    @BeforeEach
    void setUp() {
        FuncionarioDiretorClinico diretor = new FuncionarioDiretorClinico(null);
        FuncionarioMedico medico = new FuncionarioMedico(diretor);
        FuncionarioEnfermagem enfermagem = new FuncionarioEnfermagem(medico);
        recepcao = new FuncionarioRecepcao(enfermagem);
    }

    @Test
    void deveAtenderSolicitacaoNaRecepcao() {
        assertEquals("Recepção",
                recepcao.atenderSolicitacao(new SolicitacaoHospitalar(TipoSolicitacaoCadastro.getTipoSolicitacaoCadastro())));
    }

    @Test
    void deveAtenderSolicitacaoNaEnfermagem() {
        assertEquals("Enfermagem",
                recepcao.atenderSolicitacao(new SolicitacaoHospitalar(TipoSolicitacaoTriagem.getTipoSolicitacaoTriagem())));
    }

    @Test
    void deveAtenderSolicitacaoNoMedico() {
        assertEquals("Médico",
                recepcao.atenderSolicitacao(new SolicitacaoHospitalar(TipoSolicitacaoPrescricao.getTipoSolicitacaoPrescricao())));
    }

    @Test
    void deveAtenderSolicitacaoNoDiretorClinico() {
        assertEquals("Diretor Clínico",
                recepcao.atenderSolicitacao(new SolicitacaoHospitalar(TipoSolicitacaoCirurgia.getTipoSolicitacaoCirurgia())));
    }

    @Test
    void deveRetornarSemAtendimentoParaSolicitacaoNaoSuportada() {
        assertEquals("Sem atendimento",
                recepcao.atenderSolicitacao(new SolicitacaoHospitalar(TipoSolicitacaoNaoSuportada.getTipoSolicitacaoNaoSuportada())));
    }
}
