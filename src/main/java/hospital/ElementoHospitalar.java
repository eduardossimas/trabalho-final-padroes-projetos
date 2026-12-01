package hospital;

public abstract class ElementoHospitalar {

    private String descricao;

    public ElementoHospitalar(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public abstract String getEstrutura();
}
