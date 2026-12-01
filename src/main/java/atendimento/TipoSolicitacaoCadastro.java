package atendimento;

public class TipoSolicitacaoCadastro implements TipoSolicitacao {

    private static TipoSolicitacaoCadastro tipo = new TipoSolicitacaoCadastro();

    private TipoSolicitacaoCadastro() {};

    public static TipoSolicitacaoCadastro getTipoSolicitacaoCadastro() {
        return tipo;
    }
}
