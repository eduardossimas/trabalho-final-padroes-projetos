package atendimento;

public class AtendimentoBase implements IAtendimento {

    public float valor;

    public AtendimentoBase() {
    }

    public AtendimentoBase(float valor) {
        this.valor = valor;
    }

    @Override
    public float getValor() {
        return valor;
    }

    @Override
    public String getEstrutura() {
        return "Atendimento Básico";
    }
}
