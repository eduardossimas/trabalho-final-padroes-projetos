package faturamento;

public class ExameClinico implements ItemAtendimento {

    private int codigo;
    private String nomeExame;
    private float valor;

    public ExameClinico(int codigo, String nomeExame, float valor) {
        this.codigo = codigo;
        this.nomeExame = nomeExame;
        this.valor = valor;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNomeExame() {
        return nomeExame;
    }

    public float getValor() {
        return valor;
    }

    @Override
    public String aceitar(VisitorAtendimento visitor) {
        return visitor.exibirExame(this);
    }
}
