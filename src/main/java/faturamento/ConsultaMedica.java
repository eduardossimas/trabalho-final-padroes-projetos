package faturamento;

public class ConsultaMedica implements ItemAtendimento {

    private int codigo;
    private String especialidade;
    private float valor;

    public ConsultaMedica(int codigo, String especialidade, float valor) {
        this.codigo = codigo;
        this.especialidade = especialidade;
        this.valor = valor;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public float getValor() {
        return valor;
    }

    @Override
    public String aceitar(VisitorAtendimento visitor) {
        return visitor.exibirConsulta(this);
    }
}
