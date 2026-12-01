package atendimento;

public class AdicionalAcompanhamento extends AtendimentoDecorator {

    public AdicionalAcompanhamento(IAtendimento atendimento) {
        super(atendimento);
    }

    @Override
    public float getPercentualAdicional() {
        return 10.0f;
    }

    @Override
    public String getNomeAdicional() {
        return "Acompanhamento";
    }
}
