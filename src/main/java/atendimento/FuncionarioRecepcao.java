package atendimento;

public class FuncionarioRecepcao extends FuncionarioHospital {

    public FuncionarioRecepcao(FuncionarioHospital superior) {
        listaSolicitacoes.add(TipoSolicitacaoCadastro.getTipoSolicitacaoCadastro());
        setFuncionarioSuperior(superior);
    }

    @Override
    public String getDescricaoCargo() {
        return "Recepção";
    }
}
