package monitoramento;

public abstract class Monitoramento {

    protected Dispositivo dispositivo;
    protected float custoBase;

    public Monitoramento(float custoBase) {
        this.custoBase = custoBase;
    }

    public void setDispositivo(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void setCustoBase(float custoBase) {
        this.custoBase = custoBase;
    }

    public abstract float calcularCusto();
}
