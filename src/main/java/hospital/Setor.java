package hospital;

public class Setor extends ElementoHospitalar {

    private int quantidadeLeitos;

    public Setor(String descricao, int quantidadeLeitos) {
        super(descricao);
        this.quantidadeLeitos = quantidadeLeitos;
    }

    public int getQuantidadeLeitos() {
        return quantidadeLeitos;
    }

    public void setQuantidadeLeitos(int quantidadeLeitos) {
        this.quantidadeLeitos = quantidadeLeitos;
    }

    @Override
    public String getEstrutura() {
        return "Setor: " + this.getDescricao() + " - leitos: " + this.quantidadeLeitos + "\n";
    }
}
