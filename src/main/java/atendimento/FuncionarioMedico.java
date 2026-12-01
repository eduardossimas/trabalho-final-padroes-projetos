package atendimento;

public class FuncionarioMedico extends FuncionarioHospital {

    public FuncionarioMedico(FuncionarioHospital superior) {
        listaSolicitacoes.add(TipoSolicitacaoPrescricao.getTipoSolicitacaoPrescricao());
        setFuncionarioSuperior(superior);
    }

    @Override
    public String getDescricaoCargo() {
        return "Médico";
    }
}
