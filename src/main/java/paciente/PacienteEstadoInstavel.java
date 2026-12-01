package paciente;

public class PacienteEstadoInstavel extends PacienteEstado {

    private PacienteEstadoInstavel() {};
    private static PacienteEstadoInstavel instance = new PacienteEstadoInstavel();
    public static PacienteEstadoInstavel getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Instável";
    }

    @Override
    public boolean estabilizar(Paciente paciente) {
        paciente.setEstado(PacienteEstadoEstavel.getInstance());
        return true;
    }

    @Override
    public boolean declararObito(Paciente paciente) {
        paciente.setEstado(PacienteEstadoObito.getInstance());
        return true;
    }
}
