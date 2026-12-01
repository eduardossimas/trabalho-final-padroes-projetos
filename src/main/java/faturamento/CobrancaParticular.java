package faturamento;

public class CobrancaParticular implements EstrategiaCobranca {

    @Override
    public float calcular(float valorBase, float valorAdicional) {
        return valorBase + valorAdicional;
    }
}
