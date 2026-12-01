package prontuario;

public class FabricaCirurgica implements FabricaAtendimento {

    @Override
    public ProtocoloAtendimento createProtocolo() {
        return new ProtocoloCirurgico();
    }

    @Override
    public DocumentoProntuario createProntuario() {
        return new ProntuarioCirurgico();
    }
}
