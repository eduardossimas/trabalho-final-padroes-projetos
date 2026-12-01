package atendimento;

public class AdicionalPrioritario extends AtendimentoDecorator {

    public AdicionalPrioritario(IAtendimento atendimento) {
        super(atendimento);
    }

    @Override
    public float getPercentualAdicional() {
        return 15.0f;
    }

    @Override
    public String getNomeAdicional() {
        return "Prioritário";
    }
}
