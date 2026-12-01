package atendimento;

public class FuncionarioEnfermagem extends FuncionarioHospital {

    public FuncionarioEnfermagem(FuncionarioHospital superior) {
        listaSolicitacoes.add(TipoSolicitacaoTriagem.getTipoSolicitacaoTriagem());
        setFuncionarioSuperior(superior);
    }

    @Override
    public String getDescricaoCargo() {
        return "Enfermagem";
    }
}
