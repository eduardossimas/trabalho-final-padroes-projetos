package paciente;

public class PacienteEstadoEstavel extends PacienteEstado {

    private PacienteEstadoEstavel() {};
    private static PacienteEstadoEstavel instance = new PacienteEstadoEstavel();
    public static PacienteEstadoEstavel getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Estável";
    }

    @Override
    public boolean agravar(Paciente paciente) {
        paciente.setEstado(PacienteEstadoInstavel.getInstance());
        return true;
    }

    @Override
    public boolean darAlta(Paciente paciente) {
        paciente.setEstado(PacienteEstadoAlta.getInstance());
        return true;
    }

    @Override
    public boolean declararObito(Paciente paciente) {
        paciente.setEstado(PacienteEstadoObito.getInstance());
        return true;
    }
}
