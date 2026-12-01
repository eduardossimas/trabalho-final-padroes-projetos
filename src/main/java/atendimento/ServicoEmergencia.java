package atendimento;

public class ServicoEmergencia implements IServicoAtendimento {

    @Override
    public String executar() {
        return "Atendimento de emergência efetivado";
    }

    @Override
    public String cancelar() {
        return "Atendimento de emergência cancelado";
    }
}
