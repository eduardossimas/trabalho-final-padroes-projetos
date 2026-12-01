package faturamento;

public interface VisitorAtendimento {
    String exibirConsulta(ConsultaMedica consulta);
    String exibirExame(ExameClinico exame);
    String exibirInternacao(Internacao internacao);
}
