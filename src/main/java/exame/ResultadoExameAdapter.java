package exame;

public class ResultadoExameAdapter extends ResultadoNumericoLegado {

    private IResultadoExame resultadoClassificacao;

    public ResultadoExameAdapter(IResultadoExame resultadoClassificacao) {
        this.resultadoClassificacao = resultadoClassificacao;
    }

    public String recuperarResultado() {
        if (this.getValorNumerico() >= 9.0f) {
            resultadoClassificacao.setResultado("Crítico");
        } else if (this.getValorNumerico() >= 7.0f) {
            resultadoClassificacao.setResultado("Alterado");
        } else {
            resultadoClassificacao.setResultado("Normal");
        }
        return resultadoClassificacao.getResultado();
    }

    public void salvarResultado() {
        if (resultadoClassificacao.getResultado().equals("Crítico")) {
            this.setValorNumerico(9.5f);
        } else if (resultadoClassificacao.getResultado().equals("Alterado")) {
            this.setValorNumerico(7.5f);
        } else {
            this.setValorNumerico(5.0f);
        }
    }
}
