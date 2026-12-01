package atendimento;

public class ServicoConsulta implements IServicoAtendimento {

    @Override
    public String executar() {
        return "Consulta efetivada";
    }

    @Override
    public String cancelar() {
        return "Consulta cancelada";
    }
}
