package monitoramento;

public class MonitoramentoSinaisVitais extends Monitoramento {

    private int numHoras;

    public MonitoramentoSinaisVitais(float custoBase) {
        super(custoBase);
    }

    public void setNumHoras(int numHoras) {
        this.numHoras = numHoras;
    }

    @Override
    public float calcularCusto() {
        return this.custoBase * this.numHoras * (1 + this.dispositivo.percentualCusto());
    }
}
