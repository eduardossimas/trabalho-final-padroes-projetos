package monitoramento;

public class MonitoramentoBasico extends Monitoramento {

    public MonitoramentoBasico(float custoBase) {
        super(custoBase);
    }

    @Override
    public float calcularCusto() {
        return this.custoBase;
    }
}
