package paciente;

public class PacienteEstadoTriagem extends PacienteEstado {

    private PacienteEstadoTriagem() {};
    private static PacienteEstadoTriagem instance = new PacienteEstadoTriagem();
    public static PacienteEstadoTriagem getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Triagem";
    }

    @Override
    public boolean internar(Paciente paciente) {
        paciente.setEstado(PacienteEstadoEstavel.getInstance());
        return true;
    }

    @Override
    public boolean darAlta(Paciente paciente) {
        paciente.setEstado(PacienteEstadoAlta.getInstance());
        return true;
    }
}
