package paciente;

public class SetorExames extends SetorPendencia {

    private static SetorExames exames = new SetorExames();

    private SetorExames() {};

    public static SetorExames getInstancia() {
        return exames;
    }
}
