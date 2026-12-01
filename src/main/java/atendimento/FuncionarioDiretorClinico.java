package atendimento;

public class FuncionarioDiretorClinico extends FuncionarioHospital {

    public FuncionarioDiretorClinico(FuncionarioHospital superior) {
        listaSolicitacoes.add(TipoSolicitacaoCirurgia.getTipoSolicitacaoCirurgia());
        setFuncionarioSuperior(superior);
    }

    @Override
    public String getDescricaoCargo() {
        return "Diretor Clínico";
    }
}
