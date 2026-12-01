package atendimento;

public class ProcessamentoEmergencia extends ProcessamentoAtendimento {

    @Override
    public String verificarPrioridade() {
        if (this.calcularIndiceRisco() >= 7.0f) {
            return "Crítica";
        } else {
            return "Urgente";
        }
    }

    @Override
    public String getTipoAtendimento() {
        return "AtendimentoEmergencia";
    }
}
