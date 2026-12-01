package faturamento;

public class ContaPaciente {

    private float valorFinal;

    public float getValorFinal() {
        return valorFinal;
    }

    public void cobrarSUS(float valorBase, float valorAdicional) {
        FaturamentoHospitalar faturamento = new FaturamentoHospitalar(valorBase, valorAdicional);
        this.valorFinal = faturamento.calcular(new CobrancaSUS());
    }

    public void cobrarConvenio(float valorBase, float valorAdicional) {
        FaturamentoHospitalar faturamento = new FaturamentoHospitalar(valorBase, valorAdicional);
        this.valorFinal = faturamento.calcular(new CobrancaConvenio());
    }

    public void cobrarParticular(float valorBase, float valorAdicional) {
        FaturamentoHospitalar faturamento = new FaturamentoHospitalar(valorBase, valorAdicional);
        this.valorFinal = faturamento.calcular(new CobrancaParticular());
    }

    public void calcularParcela(float valorTotal, float numeroParcelas) {
        FaturamentoHospitalar faturamento = new FaturamentoHospitalar(valorTotal, numeroParcelas);
        this.valorFinal = faturamento.calcular(new CobrancaParcelada());
    }
}
