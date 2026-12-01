package paciente;

public class PacienteFacade {

    public static boolean verificarPendenciasAlta(Paciente paciente) {
        if (SetorFarmacia.getInstancia().verificarPacienteComPendencia(paciente)) {
            return false;
        }
        if (SetorExames.getInstancia().verificarPacienteComPendencia(paciente)) {
            return false;
        }
        if (SetorFinanceiro.getInstancia().verificarPacienteComPendencia(paciente)) {
            return false;
        }
        return true;
    }
}
