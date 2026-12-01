package faturamento;

public class RelatorioTextoVisitor implements VisitorAtendimento {

    public String exibir(ItemAtendimento item) {
        return item.aceitar(this);
    }

    @Override
    public String exibirConsulta(ConsultaMedica consulta) {
        return "ConsultaMedica{" +
                "codigo=" + consulta.getCodigo() +
                ", especialidade='" + consulta.getEspecialidade() + '\'' +
                ", valor=" + consulta.getValor() +
                '}';
    }

    @Override
    public String exibirExame(ExameClinico exame) {
        return "ExameClinico{" +
                "codigo=" + exame.getCodigo() +
                ", nomeExame='" + exame.getNomeExame() + '\'' +
                ", valor=" + exame.getValor() +
                '}';
    }

    @Override
    public String exibirInternacao(Internacao internacao) {
        return "Internacao{" +
                "codigo=" + internacao.getCodigo() +
                ", setor='" + internacao.getSetor() + '\'' +
                ", dias=" + internacao.getDias() +
                ", valorDiaria=" + internacao.getValorDiaria() +
                '}';
    }
}
