package exame;

public class ExameLaboratorial {

    IResultadoExame resultado;
    ResultadoExameAdapter persistencia;

    public ExameLaboratorial() {
        resultado = new ResultadoClassificacao();
        persistencia = new ResultadoExameAdapter(resultado);
    }

    public void setResultado(String classificacao) {
        resultado.setResultado(classificacao);
        persistencia.salvarResultado();
    }

    public String getResultado() {
        return persistencia.recuperarResultado();
    }

    public float getValorNumerico() {
        return persistencia.getValorNumerico();
    }
}
