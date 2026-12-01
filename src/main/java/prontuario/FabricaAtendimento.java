package prontuario;

public interface FabricaAtendimento {
    ProtocoloAtendimento createProtocolo();
    DocumentoProntuario createProntuario();
}
