package atendimento;

public class TipoSolicitacaoTriagem implements TipoSolicitacao {

    private static TipoSolicitacaoTriagem tipo = new TipoSolicitacaoTriagem();

    private TipoSolicitacaoTriagem() {};

    public static TipoSolicitacaoTriagem getTipoSolicitacaoTriagem() {
        return tipo;
    }
}
