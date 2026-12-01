package atendimento;

public class ServicoAtendimentoFactory {

    public static IServicoAtendimento obterServico(String servico) {
        Class<?> classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("atendimento.Servico" + servico);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Serviço inexistente");
        }
        if (!(objeto instanceof IServicoAtendimento)) {
            throw new IllegalArgumentException("Serviço inválido");
        }
        return (IServicoAtendimento) objeto;
    }
}
