package paciente;

public class SetorFarmacia extends SetorPendencia {

    private static SetorFarmacia farmacia = new SetorFarmacia();

    private SetorFarmacia() {};

    public static SetorFarmacia getInstancia() {
        return farmacia;
    }
}
