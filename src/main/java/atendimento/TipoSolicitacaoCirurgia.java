package atendimento;

public class TipoSolicitacaoCirurgia implements TipoSolicitacao {

    private static TipoSolicitacaoCirurgia tipo = new TipoSolicitacaoCirurgia();

    private TipoSolicitacaoCirurgia() {};

    public static TipoSolicitacaoCirurgia getTipoSolicitacaoCirurgia() {
        return tipo;
    }
}
