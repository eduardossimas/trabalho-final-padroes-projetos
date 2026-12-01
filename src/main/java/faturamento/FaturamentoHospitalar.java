package faturamento;

public class FaturamentoHospitalar {

    private float valor1;
    private float valor2;

    public FaturamentoHospitalar(float valor1, float valor2) {
        this.valor1 = valor1;
        this.valor2 = valor2;
    }

    public float calcular(EstrategiaCobranca estrategia) {
        return estrategia.calcular(valor1, valor2);
    }
}
