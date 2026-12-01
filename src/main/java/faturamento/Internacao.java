package faturamento;

public class Internacao implements ItemAtendimento {

    private int codigo;
    private String setor;
    private int dias;
    private float valorDiaria;

    public Internacao(int codigo, String setor, int dias, float valorDiaria) {
        this.codigo = codigo;
        this.setor = setor;
        this.dias = dias;
        this.valorDiaria = valorDiaria;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getSetor() {
        return setor;
    }

    public int getDias() {
        return dias;
    }

    public float getValorDiaria() {
        return valorDiaria;
    }

    @Override
    public String aceitar(VisitorAtendimento visitor) {
        return visitor.exibirInternacao(this);
    }
}
