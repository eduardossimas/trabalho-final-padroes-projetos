package atendimento;

public abstract class AtendimentoDecorator implements IAtendimento {

    private IAtendimento atendimento;

    public AtendimentoDecorator(IAtendimento atendimento) {
        this.atendimento = atendimento;
    }

    public IAtendimento getAtendimento() {
        return atendimento;
    }

    public void setAtendimento(IAtendimento atendimento) {
        this.atendimento = atendimento;
    }

    public abstract float getPercentualAdicional();

    @Override
    public float getValor() {
        return this.atendimento.getValor() * (1 + (this.getPercentualAdicional() / 100));
    }

    public abstract String getNomeAdicional();

    @Override
    public String getEstrutura() {
        return this.atendimento.getEstrutura() + "/" + this.getNomeAdicional();
    }
}
