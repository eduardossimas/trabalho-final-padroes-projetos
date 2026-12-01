package exame;

public class ResultadoClassificacao implements IResultadoExame {

    private String classificacao;

    @Override
    public String getResultado() {
        return this.classificacao;
    }

    @Override
    public void setResultado(String classificacao) {
        this.classificacao = classificacao;
    }
}
