package faturamento;

public class CobrancaParcelada implements EstrategiaCobranca {

    @Override
    public float calcular(float valorTotal, float numeroParcelas) {
        if (numeroParcelas == 0) {
            throw new IllegalArgumentException("Divisão por zero");
        } else {
            return valorTotal / numeroParcelas;
        }
    }
}
