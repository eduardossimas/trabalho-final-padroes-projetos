package prontuario;

public class AberturaProntuario {

    private ProtocoloAtendimento protocolo;
    private DocumentoProntuario prontuario;

    public AberturaProntuario(FabricaAtendimento fabrica) {
        this.protocolo = fabrica.createProtocolo();
        this.prontuario = fabrica.createProntuario();
    }

    public String emitirProtocolo() {
        return this.protocolo.emitir();
    }

    public String emitirProntuario() {
        return this.prontuario.emitir();
    }
}
