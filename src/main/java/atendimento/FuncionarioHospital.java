package atendimento;

import java.util.ArrayList;

public abstract class FuncionarioHospital {

    protected ArrayList<TipoSolicitacao> listaSolicitacoes = new ArrayList<>();
    private FuncionarioHospital funcionarioSuperior;

    public FuncionarioHospital getFuncionarioSuperior() {
        return funcionarioSuperior;
    }

    public void setFuncionarioSuperior(FuncionarioHospital funcionarioSuperior) {
        this.funcionarioSuperior = funcionarioSuperior;
    }

    public abstract String getDescricaoCargo();

    public String atenderSolicitacao(SolicitacaoHospitalar solicitacao) {
        if (listaSolicitacoes.contains(solicitacao.getTipoSolicitacao())) {
            return getDescricaoCargo();
        } else {
            if (funcionarioSuperior != null) {
                return funcionarioSuperior.atenderSolicitacao(solicitacao);
            } else {
                return "Sem atendimento";
            }
        }
    }
}
