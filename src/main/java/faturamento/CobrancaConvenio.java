package faturamento;

public class CobrancaConvenio implements EstrategiaCobranca {

    @Override
    public float calcular(float valorBase, float valorAdicional) {
        return (valorBase + valorAdicional) * 0.3f;
    }
}
