package prontuario;

public class ProtocoloCirurgico implements ProtocoloAtendimento {

    @Override
    public String emitir() {
        return "Protocolo de Atendimento Cirúrgico";
    }
}
