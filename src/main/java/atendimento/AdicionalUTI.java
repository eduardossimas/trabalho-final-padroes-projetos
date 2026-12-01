package atendimento;

public class AdicionalUTI extends AtendimentoDecorator {

    public AdicionalUTI(IAtendimento atendimento) {
        super(atendimento);
    }

    @Override
    public float getPercentualAdicional() {
        return 50.0f;
    }

    @Override
    public String getNomeAdicional() {
        return "UTI";
    }
}
