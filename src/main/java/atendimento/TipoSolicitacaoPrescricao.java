package atendimento;

public class TipoSolicitacaoPrescricao implements TipoSolicitacao {

    private static TipoSolicitacaoPrescricao tipo = new TipoSolicitacaoPrescricao();

    private TipoSolicitacaoPrescricao() {};

    public static TipoSolicitacaoPrescricao getTipoSolicitacaoPrescricao() {
        return tipo;
    }
}
