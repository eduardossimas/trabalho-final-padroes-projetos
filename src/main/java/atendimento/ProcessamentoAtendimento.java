package atendimento;

public abstract class ProcessamentoAtendimento {

    private int codigo;
    protected String nomePaciente;
    private float pressaoSistolica;
    private float temperatura;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public float getPressaoSistolica() {
        return pressaoSistolica;
    }

    public void setPressaoSistolica(float pressaoSistolica) {
        this.pressaoSistolica = pressaoSistolica;
    }

    public float getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
    }

    public float calcularIndiceRisco() {
        return (this.pressaoSistolica / 20.0f) + (this.temperatura - 36.0f);
    }

    public abstract String verificarPrioridade();

    public String getTipoAtendimento() {
        return "Atendimento";
    }

    public String getInfo() {
        return getTipoAtendimento() + "{" +
                "codigo=" + this.codigo +
                ", paciente='" + this.nomePaciente + '\'' +
                ", prioridade=" + this.verificarPrioridade() +
                '}';
    }
}
