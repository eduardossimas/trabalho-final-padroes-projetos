package atendimento;

public class ProcessamentoRotina extends ProcessamentoAtendimento {

    @Override
    public String verificarPrioridade() {
        if (this.calcularIndiceRisco() >= 8.0f) {
            return "Alta";
        } else {
            return "Normal";
        }
    }
}
