package prontuario;

public class ProtocoloClinico implements ProtocoloAtendimento {

    @Override
    public String emitir() {
        return "Protocolo de Atendimento Clínico";
    }
}
