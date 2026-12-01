package prontuario;

public class FabricaClinica implements FabricaAtendimento {

    @Override
    public ProtocoloAtendimento createProtocolo() {
        return new ProtocoloClinico();
    }

    @Override
    public DocumentoProntuario createProntuario() {
        return new ProntuarioClinico();
    }
}
