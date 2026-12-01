package atendimento;

public class TipoSolicitacaoNaoSuportada implements TipoSolicitacao {

    private static TipoSolicitacaoNaoSuportada tipo = new TipoSolicitacaoNaoSuportada();

    private TipoSolicitacaoNaoSuportada() {};

    public static TipoSolicitacaoNaoSuportada getTipoSolicitacaoNaoSuportada() {
        return tipo;
    }
}
