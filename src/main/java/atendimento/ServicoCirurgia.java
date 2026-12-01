package atendimento;

public class ServicoCirurgia implements IServicoAtendimento {

    @Override
    public String executar() {
        return "Cirurgia efetivada";
    }

    @Override
    public String cancelar() {
        return "Cirurgia cancelada";
    }
}
