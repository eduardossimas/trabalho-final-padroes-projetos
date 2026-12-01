package monitoramento;

public class MonitoramentoCardiaco extends Monitoramento {

    public MonitoramentoCardiaco(float custoBase) {
        super(custoBase);
    }

    @Override
    public float calcularCusto() {
        return this.custoBase * (1 + this.dispositivo.percentualCusto());
    }
}
