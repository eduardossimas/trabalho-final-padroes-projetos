package faturamento;

public interface EstrategiaCobranca {
    float calcular(float valorBase, float valorAdicional);
}
