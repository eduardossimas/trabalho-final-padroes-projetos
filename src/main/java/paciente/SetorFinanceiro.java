package paciente;

public class SetorFinanceiro extends SetorPendencia {

    private static SetorFinanceiro financeiro = new SetorFinanceiro();

    private SetorFinanceiro() {};

    public static SetorFinanceiro getInstancia() {
        return financeiro;
    }
}
