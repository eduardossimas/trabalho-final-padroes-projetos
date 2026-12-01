package hospital;

public class ControleHospitalar {

    private ControleHospitalar() {};
    private static ControleHospitalar instance = new ControleHospitalar();
    public static ControleHospitalar getInstance() {
        return instance;
    }

    private String nomeHospital;
    private String usuarioLogado;
    private int leitosTotais;
    private int leitosOcupados;

    public String getNomeHospital() {
        return nomeHospital;
    }

    public void setNomeHospital(String nomeHospital) {
        this.nomeHospital = nomeHospital;
    }

    public String getUsuarioLogado() {
        return usuarioLogado;
    }

    public void setUsuarioLogado(String usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public int getLeitosTotais() {
        return leitosTotais;
    }

    public void setLeitosTotais(int leitosTotais) {
        this.leitosTotais = leitosTotais;
    }

    public int getLeitosOcupados() {
        return leitosOcupados;
    }

    public void setLeitosOcupados(int leitosOcupados) {
        this.leitosOcupados = leitosOcupados;
    }

    public boolean ocuparLeito() {
        if (this.leitosOcupados >= this.leitosTotais) {
            return false;
        }
        this.leitosOcupados++;
        return true;
    }

    public boolean liberarLeito() {
        if (this.leitosOcupados <= 0) {
            return false;
        }
        this.leitosOcupados--;
        return true;
    }

    public int getLeitosDisponiveis() {
        return this.leitosTotais - this.leitosOcupados;
    }
}
