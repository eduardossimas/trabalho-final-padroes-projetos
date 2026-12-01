package hospital;

public class ProfissionalSaude {

    private String nome;
    private boolean medicoAutorizado;

    public ProfissionalSaude(String nome, boolean medicoAutorizado) {
        this.nome = nome;
        this.medicoAutorizado = medicoAutorizado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isMedicoAutorizado() {
        return medicoAutorizado;
    }

    public void setMedicoAutorizado(boolean medicoAutorizado) {
        this.medicoAutorizado = medicoAutorizado;
    }
}
